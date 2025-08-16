const apiReadToken =
  'eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiI3ZjQ0MGUyNWY4OTZiM2VkZGEyOWQ4NGYwMzA1YzUyZSIsIm5iZiI6MTc0NzcyNTMxMy41Nywic3ViIjoiNjgyYzJjMDE5Y2ExN2M5MTgyNjQ5M2Q2Iiwic2NvcGVzIjpbImFwaV9yZWFkIl0sInZlcnNpb24iOjF9.uj3UrIH8igKoGflflHVIqc4WvW78uD9fQPQCyxoADlc';

export async function loadGenres() {
  const options = {
    method: 'GET',
    headers: {
      accept: 'application/json',
      Authorization: `Bearer ${apiReadToken}`,
    },
  };

  const response = await fetch('https://api.themoviedb.org/3/genre/movie/list?language=ko', options);

  const json = await response.json();
  return json;
}

export async function loadMovies(genreId = '') {
  const options = {
    method: 'GET',
    headers: {
      accept: 'application/json',
      Authorization: `Bearer ${apiReadToken}`,
    },
  };

  const response = await fetch(
    `https://api.themoviedb.org/3/discover/movie?include_adult=false&include_video=true&language=ko-KR&page=1&region=ko&sort_by=popularity.desc&with_genres=${genreId}`,
    options
  );

  const json = await response.json();
  return json;
}

export async function loadMovie(movieId) {
  const options = {
    method: 'GET',
    headers: {
      accept: 'application/json',
      Authorization: `Bearer ${apiReadToken}`,
    },
  };

  const response = await fetch(`https://api.themoviedb.org/3/movie/${movieId}?language=ko-KR`, options);
  const json = await response.json();
  return json;
}

export async function loadActors(movieId) {
  const options = {
    method: 'GET',
    headers: {
      accept: 'application/json',
      Authorization: `Bearer ${apiReadToken}`,
    },
  };

  const response = await fetch(`https://api.themoviedb.org/3/movie/${movieId}/credits?language=ko-KR`, options);
  const json = await response.json();
  return json;
}

export async function loadActorsMovie(actorId) {
  const options = {
    method: 'GET',
    headers: {
      accept: 'application/json',
      Authorization: `Bearer ${apiReadToken}`,
    },
  };

  const response = await fetch(`https://api.themoviedb.org/3/person/${actorId}/movie_credits?language=ko-KR`, options);

  const json = await response.json();
  return json;
}

export async function loadSimilarMovies(movieId) {
  const options = {
    method: 'GET',
    headers: {
      accept: 'application/json',
      Authorization: `Bearer ${apiReadToken}`,
    },
  };

  const response = await fetch(`https://api.themoviedb.org/3/movie/${movieId}/similar?language=ko-KR&page=1`, options);
  const json = await response.json();
  return json;
}

export async function searchMovies(searchKeyword) {
  const options = {
    method: 'GET',
    headers: {
      accept: 'application/json',
      Authorization: `Bearer ${apiReadToken}`,
    },
  };

  const response = await fetch(
    `https://api.themoviedb.org/3/search/movie?query=${searchKeyword}&include_adult=false&language=ko-KR&page=1`,
    options
  );
  const json = await response.json();
  return json.results;
}
