import Login from '../components/articles/Login';
import Root from '../components/root/Root';
import TaskApp from '../components/tasks/TaskApp';
import ArticleLayout from '../layout/ArticleLayout';
import { articleRouter } from './articleRouter';

export const rootRouter = [
  {
    // path가 공백인 것들에 대해서만 index: true를 주면 http://localhost:3000로 전달된다.
    index: true,
    //   path: '', // http://localhost:3000
    element: <Root />,
  },
  {
    path: 'task', // http://localhost:3000/task
    element: <TaskApp />,
  },
  {
    path: 'article/', // http://localhost:3000/article
    element: <ArticleLayout />,
    children: articleRouter,
  },
  {
    path: 'login', // http://localhost:3000/login
    element: <Login />,
  },
];
