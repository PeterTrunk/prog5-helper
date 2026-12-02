import { Component, input, output } from '@angular/core';
import { Author } from '../author';

@Component({
  selector: 'app-author-list',
  imports: [],
  templateUrl: './author-list.html',
  styleUrl: './author-list.css',
})
export class AuthorList {
  readonly authors = input.required<Author[]>();
  readonly selectedId = input<number | null>(null);
  readonly edit = output<Author>();
  readonly remove = output<Author>();
}
