package hu.mik.pte.prog5.demo.ui;

import hu.mik.pte.prog5.demo.model.Author;
import hu.mik.pte.prog5.demo.model.AuthorProfile;
import hu.mik.pte.prog5.demo.model.Book;
import hu.mik.pte.prog5.demo.repository.LibraryRepository;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.ListItem;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.UnorderedList;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.splitlayout.SplitLayout;
import com.vaadin.flow.component.textfield.TextField;

import java.util.List;
import java.util.Optional;

class AuthorsView extends SplitLayout {

    private final LibraryRepository repository;
    private final Grid<Author> grid = new Grid<>();
    private final TextField name = new TextField("Name");
    private final VerticalLayout details = new VerticalLayout();

    AuthorsView(LibraryRepository repository) {
        this.repository = repository;

        grid.addColumn(Author::id).setHeader("ID").setAutoWidth(true).setFlexGrow(0);
        grid.addColumn(Author::name).setHeader("Name");
        grid.asSingleSelect().addValueChangeListener(e -> {
            if (e.getValue() != null) {
                name.setValue(e.getValue().name());
            }
            showDetails(e.getValue());
        });

        var add = new Button("Add", e -> {
            Author created = Safe.get(() -> repository.insertAuthor(new Author(null, name.getValue())), null);
            if (created != null) {
                refresh();
                grid.select(created);
            }
        });
        var rename = new Button("Rename", e -> selected().ifPresent(author -> {
            if (Safe.run(() -> repository.updateAuthor(new Author(author.id(), name.getValue())))) {
                refresh();
            }
        }));
        var delete = new Button("Delete", e -> selected().ifPresent(author -> {
            if (Safe.run(() -> repository.deleteAuthor(author.id()))) {
                refresh();
            }
        }));
        var reload = new Button("Refresh", e -> refresh());

        var toolbar = new HorizontalLayout(name, add, rename, delete, reload);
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
        grid.setItems(Safe.get(repository::findAllAuthors, List.of()));
        showDetails(null);
    }

    private Optional<Author> selected() {
        return grid.getSelectedItems().stream().findFirst();
    }

    private void showDetails(Author author) {
        details.removeAll();
        if (author == null) {
            details.add(new Paragraph("Select an author."));
            return;
        }
        details.add(new H3(author.name()));

        details.add(new H4("Profile"));
        Optional<AuthorProfile> profile = Safe.get(() -> repository.findProfileByAuthorId(author.id()), Optional.empty());
        profile.ifPresentOrElse(p -> {
            details.add(new Paragraph(p.bio()));
            if (p.website() != null) {
                details.add(new Anchor(p.website(), p.website()));
            }
        }, () -> details.add(new Paragraph("No profile.")));

        details.add(new H4("Books"));
        Integer count = Safe.get(()-> repository.countBooksByAuthorId(author.id()),null);
        if(count != null ){
            details.add(new Paragraph("Book count:"+ count));
        }
        List<Book> books = Safe.get(() -> repository.findBooksByAuthorId(author.id()), List.of());
        if (books.isEmpty()) {
            details.add(new Paragraph("No books."));
        } else {
            var list = new UnorderedList();
            books.forEach(b -> list.add(new ListItem(b.title() + " (" + b.publishedYear() + ")")));
            details.add(list);
        }
    }
}
