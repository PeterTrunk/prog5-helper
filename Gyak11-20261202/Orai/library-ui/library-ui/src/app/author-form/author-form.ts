import { Component, effect, input, output } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Author, AuthorRequest } from '../author';

@Component({
  selector: 'app-author-form',
  imports: [ReactiveFormsModule],
  templateUrl: './author-form.html',
  styleUrl: './author-form.css',
})
export class AuthorForm {

  readonly author = input<Author | null>(null);
  readonly save = output<AuthorRequest>();
  readonly cancel = output<void>();

  protected readonly form = new FormGroup({
    name: new FormControl('', {
      nonNullable: true,
      validators: [Validators.required, Validators.maxLength(100)],
    }),
  });

  constructor() {
    effect(()=>
      {
        this.form.reset({name:this.author()?.name ?? ''})
      }
    )
  }
  protected submit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.save.emit(this.form.getRawValue());
    this.form.reset();
  }
}
