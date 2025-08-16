import { Outlet } from 'react-router-dom';
import HeaderNavigation from './HeaderNavigation';
import { useDispatch, useSelector } from 'react-redux';
import { userInfoCustomActions } from '../stores/toolkit/slice/userInfoSlice';
import Chat from '../components/sockets/Chat';

export default function RootLayout() {
  const jwt = localStorage.getItem('token');
  const userInfo = useSelector((store) => store.userInfo);
  const rootDispatcher = useDispatch();
  if (jwt && !userInfo.email) {
    rootDispatcher(userInfoCustomActions.reload());
  }

  return (
    <div className="main-container">
      {userInfo.email && <Chat userInfo={userInfo} />}
      <HeaderNavigation />
      <Outlet />
    </div>
  );
}
