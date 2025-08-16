import { Stomp } from '@stomp/stompjs';

// WebSocket에 연결할 객체
// WebSocket과 연결이 완료되면, 해당 변수에는 연결 객체가 할당된다.
export let stompClient = null;

// WebSocket에 연결을 수행하는 함수.
export const connect = (setConnected, setTopicList) => {
  // 웹 소켓에 연결한다.
  const socket = new WebSocket('ws://localhost:8080/ws');
  // 연결 중인 웹 소켓을 stompCLient에게 할당한다.
  stompClient = Stomp.over(socket);
  // 웹 소켓에 연결이 완료되면, 콜백함수를 실행한다.
  stompClient.connect({}, () => {
    setConnected(true);
    stompClient.subscribe(`/sub/topics`, (message) => {
      const { topics } = JSON.parse(message.body);
      setTopicList(topics);
    });
  });
};

// WebSocket과 연결을 끊는 함수.
export const disconnect = (setConnected) => {
  if (stompClient) {
    setConnected(false);
    stompClient.disconnect();
  }
};

// 웹 소켓 서버로 메시지를 전송하는 함수.
export const sendMessage = (topicId, pubUrl, message, userInfo) => {
  if (stompClient && message) {
    const body = {
      topicId,
      message,
      email: userInfo.email,
      name: userInfo.name,
    };
    stompClient.send(pubUrl, {}, JSON.stringify(body));
  }
};
