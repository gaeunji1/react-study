import { useDispatch } from 'react-redux';
import { Link, useNavigate } from 'react-router-dom';
import { jwtCustomActions } from '../../stores/toolkit/slice/jwtSlice';
import { userInfoCustomActions } from '../../stores/toolkit/slice/userInfoSlice';

export default function Root() {
  // const jwt = useSelector((store) => store.jwt);
  const appDispathcer = useDispatch();
  const navigate = useNavigate();

  // {jwt: aslkjsdlkfjaslfasfjaslalkfdaslfkasdfkasjdfk}
  appDispathcer(jwtCustomActions.autoLogin());
  appDispathcer(userInfoCustomActions.load(navigate, '/'));

  return (
    <div>
      React Application 입니다.
      <div>
        <Link to="/task">Task</Link>
        <Link to="/article">Articles</Link>
      </div>
    </div>
  );
}
