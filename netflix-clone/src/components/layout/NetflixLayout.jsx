import Header from '../header/Header';
import { Outlet } from 'react-router-dom';
import MovieStore from '../../stores/MovieStore';

export default function NexflixLayout() {
  return (
    <MovieStore>
      <Header />
      <Outlet />
    </MovieStore>
  );
}
