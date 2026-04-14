<template>
  <div class="page">
    <div class="chat">
      <div class="chat-title">AI Agent 智能助手</div>

      <div class="msg-list" ref="msgListRef">
        <div v-for="(item, i) in msgList" :key="i" :class="['msg', item.role]">
          <div class="bubble">{{ item.content }}</div>
        </div>
      </div>

      <div class="input-box">
        <textarea v-model="text" @keyup.enter="send" placeholder="输入消息..."></textarea>
        <button @click="send">发送</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, nextTick } from 'vue'
import axios from 'axios'

const msgList = ref([
  { role: 'bot', content: '你好！我是AI助手，有什么需要帮助的吗？' }
])
const text = ref('')
const msgListRef = ref(null)
const sessionId = ref('user-' + Date.now())

const send = async () => {
  if (!text.value) return
  const content = text.value
  text.value = ''

  msgList.value.push({ role: 'user', content })
  await nextTick()
  msgListRef.value.scrollTop = msgListRef.value.scrollHeight

  try {
    const res = await axios.get('http://localhost:8081/api/agent/chat', {
      params: { sessionId: sessionId.value, message: content }
    })
    msgList.value.push({ role: 'bot', content: res.data })
  } catch (e) {
    msgList.value.push({ role: 'bot', content: '⚠️ 后端未启动或连接失败' })
  }

  await nextTick()
  msgListRef.value.scrollTop = msgListRef.value.scrollHeight
}
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}
.page {
  width: 100vw;
  height: 100vh;
  background: #f5f7fa;
  display: flex;
  align-items: center;
  justify-content: center;
}
.chat {
  width: 750px;
  height: 800px;
  background: #fff;
  border-radius: 16px;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}
.chat-title {
  padding: 16px;
  background: #0096ff;
  color: #fff;
  font-size: 18px;
  text-align: center;
}
.msg-list {
  flex: 1;
  padding: 20px;
  overflow-y: auto;
  background: #fafbfc;
}
.msg {
  display: flex;
  margin-bottom: 16px;
}
.msg.bot {
  justify-content: flex-start;
}
.msg.user {
  justify-content: flex-end;
}
.bubble {
  max-width: 70%;
  padding: 10px 14px;
  border-radius: 12px;
  font-size: 15px;
  line-height: 1.5;
}
.bot .bubble {
  background: #fff;
  border: 1px solid #eee;
}
.user .bubble {
  background: #0096ff;
  color: #fff;
}
.input-box {
  display: flex;
  padding: 16px;
  border-top: 1px solid #eee;
}
textarea {
  flex: 1;
  height: 60px;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 8px;
  resize: none;
  font-size: 14px;
}
button {
  margin-left: 10px;
  width: 80px;
  background: #0096ff;
  color: #fff;
  border: none;
  border-radius: 8px;
  cursor: pointer;
}
</style>
