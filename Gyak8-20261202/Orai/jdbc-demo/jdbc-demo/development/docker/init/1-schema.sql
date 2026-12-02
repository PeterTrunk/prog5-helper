drop table if exists author, author_profile, book, book_genre, genre cascade ;

create table author
(
    id   bigint generated always as identity primary key,
    name varchar(100) not null
);

create table author_profile(
    author_id bigint primary key references author (id) on delete cascade,
    bio text,
    website varchar(200)
);

create table book(
    id bigint generated always as identity primary key,
    title varchar(200) not null,
    published_year int,
    author_id bigint not null references author (id)
);

create table genre (
    id bigint generated always as identity primary key,
    name varchar(50) not null unique
);

create table book_genre(
  book_id bigint not null references book (id) on delete cascade,
  genre_id bigint not null references genre (id) on delete cascade,
    primary key (book_id,genre_id)
);

create or replace function book_count(p_author_id bigint) returns integer
language sql
as $$ select count(*)::integer from book where author_id = p_author_id$$
