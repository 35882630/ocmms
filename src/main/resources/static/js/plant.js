const stompClient = new StompJs.Client({
  brokerURL: 'ws://192.168.1.193/acs',
});

stompClient.onConnect = frame => {
  setConnected(true);
  console.log('Connected: ' + frame);
  stompClient.subscribe('/topic/dashboard', greeting => {
    showGreeting(greeting);
  });
};

stompClient.onWebSocketError = error => {
  console.error('Error with websocket', error);
};

stompClient.onStompError = frame => {
  console.error('Broker reported error: ' + frame.headers['message']);
  console.error('Additional details: ' + frame.body);
};

function setConnected(connected) {
  $('#connect').prop('disabled', connected);
  $('#disconnect').prop('disabled', !connected);
  if (connected) {
    $('#conversation').show();
  } else {
    $('#conversation').hide();
  }
  $('#greetings').html('');
}

function connect() {
  stompClient.activate();
}

function disconnect() {
  stompClient.deactivate();
  setConnected(false);
  console.log('Disconnected');
}

function sendName() {
  stompClient.publish({
    destination: '/app/hello',
    body: JSON.stringify({ name: $('#name').val() }),
  });
}

function showGreeting(message) {
  const json = JSON.parse(message.body);
  let acsMessage = json.doorAccessEvent;
  //let messageElement = document.getElementById("eventMessage");
  //if (messageElement !== null) {
  if (acsMessage.inAndOutType === '1') {
    if (acsMessage.alarm) {
      var content =
        acsMessage.eventTime + ' ' + acsMessage.orgName + ' ' + acsMessage.personName + '' + acsMessage.doorName + ' 进厂 ' + ' 异常事件';
      //messageElement.innerHTML = content;
      addMessage(content);
    } else {
      var content =
        acsMessage.eventTime + ' ' + acsMessage.orgName + ' ' + acsMessage.personName + '' + acsMessage.doorName + ' 进厂 ' + ' 正常事件';
      //messageElement.innerHTML = content;
      addMessage(content);
    }
  } else {
    if (acsMessage.alarm) {
      var content =
        acsMessage.eventTime + ' ' + acsMessage.orgName + ' ' + acsMessage.personName + '' + acsMessage.doorName + ' 出厂 ' + ' 异常事件';
      //messageElement.innerHTML = content;
      addMessage(content);
    } else {
      var content =
        acsMessage.eventTime + ' ' + acsMessage.orgName + ' ' + acsMessage.personName + '' + acsMessage.doorName + ' 出厂 ' + ' 正常事件';
      //messageElement.innerHTML = content;
      addMessage(content);
    }
  }

  //}
  let jsonArray = json.summaryInformations;
  //console.log(jsonArray);
  for (i = 0; i < jsonArray.length; i++) {
    //console.log(jsonArray[i].orgGroupIndexCode);
    if (jsonArray[i].orgGroupIndexCode !== undefined) {
      let element = document.getElementById(jsonArray[i].orgGroupIndexCode);
      if (element !== null) {
        element.innerHTML = jsonArray[i].orgCount;
      }
    }
  }
}

$(function () {
  $('form').on('submit', e => e.preventDefault());
  $('#connect').click(() => connect());
  $('#disconnect').click(() => disconnect());
  $('#send').click(() => sendName());
});

// 存储所有消息 (最新消息在数组尾部)
let messages = [];
let maxLimit = 5; // 默认最多显示5条

// 渲染消息列表（只显示最新的 maxLimit 条）
function renderMessages() {
  let messageContainer = document.getElementById('messageContainer');
  if (messages.length === 0) {
    messageContainer.innerHTML = '<div class="text-muted text-center">暂无消息，点击添加</div>';
    return;
  }
  // 取最新的 maxLimit 条（从数组尾部向前取）
  const startIndex = Math.max(0, messages.length - maxLimit);
  const latestMessages = messages.slice(startIndex);
  // 生成HTML
  let html = '';
  latestMessages.forEach((msg, idx) => {
    html += `
                <div class="message-item p-2 border rounded bg-white">
                    <small class="text-secondary">#${messages.length - (messages.length - startIndex) + idx}</small>
                    <div>${escapeHtml(msg)}</div>
                    <small class="text-muted">${new Date().toLocaleTimeString()}</small>
                </div>
            `;
  });
  messageContainer.innerHTML = html;
}

// 简单防XSS
function escapeHtml(str) {
  return String(str).replace(/[&<>]/g, function (m) {
    if (m === '&') return '&amp;';
    if (m === '<') return '&lt;';
    if (m === '>') return '&gt;';
    return m;
  });
}

// 添加新消息
function addMessage(content) {
  if (!content || content.trim() === '') {
    alert('请输入消息内容');
    return false;
  }
  messages.push(content.trim());
  // 可选：如果消息数量超过最大限制的两倍，可清理最旧的（但保留最新maxLimit条即可，render会自动控制显示）
  // 但我们也可以主动裁剪数组，节省内存（按需）
  if (messages.length > maxLimit * 2) {
    // 只保留最新的 maxLimit*2 条，避免数组无限增长
    messages = messages.slice(-maxLimit * 2);
  }
  renderMessages();
  return true;
}

connect();
