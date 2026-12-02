package hu.mik.pte.prog5.demo.ui;

import hu.mik.pte.prog5.demo.model.Author;
import hu.mik.pte.prog5.demo.model.Book;
import hu.mik.pte.prog5.demo.model.Genre;
import hu.mik.pte.prog5.demo.repository.LibraryRepository;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.combobox.MultiSelectComboBox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.splitlayout.SplitLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

class BooksView extends SplitLayout {

    private final LibraryRepository repository;
    private final Grid<Book> grid = new Grid<>();
    private final TextField title = new TextField("Title");
    private final IntegerField year = new IntegerField("Year");
    private final ComboBox<Author> author = new ComboBox<>("Author");
    private final MultiSelectComboBox<Genre> genres = new MultiSelectComboBox<>("Genres");
    private final VerticalLayout details = new VerticalLayout();

    private Map<Long, String> authorNames = Map.of();
    private List<Genre> allGenres = List.of();

    BooksView(LibraryRepository repository) {
        this.repository = repository;

        grid.addColumn(Book::id).setHeader("ID").setAutoWidth(true).setFlexGrow(0);
        grid.addColumn(Book::title).setHeader("Title");
        grid.addColumn(Book::publishedYear).setHeader("Year").setAutoWidth(true).setFlexGrow(0);
        grid.addColumn(b -> authorNames.getOrDefault(b.authorId(), "?")).setHeader("Author");
        grid.asSingleSelect().addValueChangeListener(e -> showDetails(e.getValue()));

        author.setItemLabelGenerator(Author::name);
        genres.setItemLabelGenerator(Genre::name);

        var add = new Button("Add", e -> {
            Long authorId = author.getValue() == null ? null : author.getValue().id();
            List<Long> genreIds = genres.getValue().stream().map(Genre::id).toList();
            var book = new Book(null, title.getValue(), year.getValue(), authorId);
            Book created = Safe.get(() -> repository.insertBookWithGenres(book, genreIds), null);
            if (created != null) {
                refresh();
                grid.select(created);
            }
        });
        var delete = new Button("Delete", e -> selected().ifPresent(book -> {
            if (Safe.run(() -> repository.deleteBook(book.id()))) {
                refresh();
            }
        }));
        var reload = new Button("Refresh", e -> refresh());

        var toolbar = new HorizontalLayout(title, year, author, genres, add, delete, reload);
        toolbar.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.BASELINE);
        toolbar.setWrap(true);

        var left = new VerticalLayout(toolbar, grid);
        left.setSizeFull();

        addToPrimary(left);
        addToSecondary(details);
        setSplitterPosition(60);
        setSizeFull();

        refresh();
    }

    void refresh() {
        List<Author> authors = Safe.get(repository::findAllAuthors, List.of());
        authorNames = authors.stream().collect(Collectors.toMap(Author::id, Author::name));
        author.setItems(authors);

        allGenres = Safe.get(repository::findAllGenres, List.of());
        genres.setItems(allGenres);

        grid.setItems(Safe.get(repository::findAllBooks, List.of()));
        showDetails(null);
    }

    private Optional<Book> selected() {
        return grid.getSelectedItems().stream().findFirst();
    }

    private void showDetails(Book book) {
        details.removeAll();
        if (book == null) {
            details.add(new Paragraph("Select a book."));
            return;
        }
        details.add(new H3(book.title()));

        details.add(new H4("Author"));
        Optional<Author> bookAuthor = book.authorId() == null
                ? Optional.empty()
                : Safe.get(() -> repository.findAuthorById(book.authorId()), Optional.empty());
        details.add(new Paragraph(bookAuthor.map(Author::name).orElse("Unknown author.")));

        details.add(new H4("Genres "));
        List<Genre> bookGenres = Safe.get(() -> repository.findGenresByBookId(book.id()), List.of());
        if (bookGenres.isEmpty()) {
            details.add(new Paragraph("No genres."));
        }
        for (Genre genre : bookGenres) {
            var remove = new Button("Remove", e -> {
                if (Safe.run(() -> repository.removeGenreFromBook(book.id(), genre.id()))) {
                    showDetails(book);
                }
            });
            remove.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);
            var row = new HorizontalLayout(new Span(genre.name()), remove);
            row.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
            details.add(row);
        }

        Set<Long> assigned = bookGenres.stream().map(Genre::id).collect(Collectors.toSet());
        var genreToAdd = new ComboBox<Genre>("Add genre");
        genreToAdd.setItemLabelGenerator(Genre::name);
        genreToAdd.setItems(allGenres.stream().filter(g -> !assigned.contains(g.id())).toList());
        var addGenre = new Button("Add", e -> {
            if (genreToAdd.getValue() != null
                    && Safe.run(() -> repository.addGenreToBook(book.id(), genreToAdd.getValue().id()))) {
                showDetails(book);
            }
        });
        var addRow = new HorizontalLayout(genreToAdd, addGenre);
        addRow.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.BASELINE);
        details.add(addRow);
    }
}
