package hu.mik.pte.prog5.demo.ui;

import hu.mik.pte.prog5.demo.repository.LibraryRepository;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.TabSheet;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route("")
@PageTitle("Library")
public class MainView extends VerticalLayout {

    public MainView(LibraryRepository repository) {
        var authors = new AuthorsView(repository);
        var books = new BooksView(repository);

        var tabs = new TabSheet();
        tabs.add("Authors", authors);
        tabs.add("Books", books);
        tabs.setSizeFull();
        tabs.addSelectedChangeListener(e -> {
            authors.refresh();
            books.refresh();
        });

        add(tabs);
        setSizeFull();
    }
}
