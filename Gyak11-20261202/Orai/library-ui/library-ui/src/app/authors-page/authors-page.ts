import { Component, inject, OnInit, signal } from '@angular/core';
import { environment } from '../../environments/environment';
import { AuthorApi } from '../author-api';
import { Author, AuthorRequest } from '../author';
import { JsonPipe } from '@angular/common';
import { AuthorList } from '../author-list/author-list';
import { AuthorForm } from '../author-form/author-form';

@Component({
  selector: 'app-authors-page',
  imports: [JsonPipe, AuthorList, AuthorForm],
  templateUrl: './authors-page.html',
  styleUrl: './authors-page.css',
})
export class AuthorsPage implements OnInit {
  private readonly authorApi = inject(AuthorApi);
  protected readonly authors = signal<Author[] | null>(null);
  protected readonly selected = signal<Author | null>(null);
  ngOnInit(): void {
    this.load();
  }

  protected save(request: AuthorRequest) {
    const selected = this.selected();
    if (selected) {
      this.authorApi.rename(selected.id, request).subscribe(() => this.reload());
    } else {
      this.authorApi.create(request).subscribe(() => this.reload());
    }
  }

  protected reload() {
    this.selected.set(null);
    this.load();
  }
  protected remove(author:Author):void {
    if(!confirm('Delete author?')){
      return
    }
    this.authorApi.delete(author.id).subscribe(
      {
        next:()=> this.reload()
      }
    )
  }
  private load(): void {
    this.authorApi.findAll().subscribe((authors) => this.authors.set(authors));
  }
}
