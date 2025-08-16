import { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import { searchMovies } from '../../http/movieHttp';
import { MovieItem } from '../main/MovieList';

export default function Search() {
  const { search } = useParams();

  const [searchResult, setSearchResult] = useState([]);

  useEffect(() => {
    (async () => {
      const result = await searchMovies(search);
      setSearchResult(result);
    })();
  }, [search]);

  return (
    <div>
      <h1>'{search}' 검색 결과</h1>
      <div>
        {searchResult.map((movie) => (
          <MovieItem key={movie.id} {...movie} />
        ))}
      </div>
    </div>
  );
}
