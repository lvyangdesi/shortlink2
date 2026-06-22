<template>
  <div id="app">
    <div class="container">
      <h1>🔗 短链接生成器</h1>
      <p class="subtitle">本小姐帮你把长链接变短！(๑¯◡¯๑)</p>

      <div class="input-group">
        <input
          type="url"
          v-model="longUrl"
          placeholder="请输入网址，例如：https://www.bilibili.com"
          @keyup.enter="generateShortUrl"
        />
        <button @click="generateShortUrl" :disabled="loading">
          {{ loading ? '⏳ 生成中...' : '✨ 生成短链接' }}
        </button>
      </div>

      <div v-if="error" class="error">
        ❌ {{ error }}
      </div>

      <div v-if="shortUrl" class="result">
        <label>🎉 生成成功！你的短链接是：</label>
        <div class="short-url" @click="copyToClipboard">
          {{ shortUrl }}
        </div>
        <button class="copy-btn" @click="copyToClipboard">
          {{ copied ? '✅ 已复制！' : '📋 点击复制' }}
        </button>
      </div>

      <div class="footer">✨ 本小姐出品 · 前后端分离 ✨</div>
    </div>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'App',
  data() {
    return {
      longUrl: '',
      shortUrl: '',
      loading: false,
      error: '',
      copied: false
    }
  },
  methods: {
    async generateShortUrl() {
      // 清空之前的错误和结果
      this.error = ''
      this.shortUrl = ''

      // 校验URL
      const url = this.longUrl.trim()
      if (!url) {
        this.error = '请输入网址哦！(｀へ´)'
        return
      }
      if (!url.startsWith('http://') && !url.startsWith('https://')) {
        this.error = '请输入正确的网址，要以 http:// 或 https:// 开头！'
        return
      }

      this.loading = true

      try {
        // 调用后端 API
        const response = await axios.post('/api/create', null, {
          params: { url: url },
          baseURL: 'http://localhost:8080'
        })
        this.shortUrl = response.data
        this.copied = false
      } catch (error) {
        console.error('生成失败：', error)
        this.error = '生成失败啦！请检查后端服务是否启动！(╥﹏╥)'
      } finally {
        this.loading = false
      }
    },

    async copyToClipboard() {
      try {
        await navigator.clipboard.writeText(this.shortUrl)
        this.copied = true
        setTimeout(() => {
          this.copied = false
        }, 2000)
      } catch (err) {
        // 降级方案：选中文本让用户手动复制
        const el = document.querySelector('.short-url')
        const range = document.createRange()
        range.selectNode(el)
        window.getSelection().removeAllRanges()
        window.getSelection().addRange(range)
        alert('请手动复制：' + this.shortUrl)
      }
    }
  }
}
</script>

<style scoped>
* { margin: 0; padding: 0; box-sizing: border-box; }

#app {
  font-family: 'Segoe UI', 'PingFang SC', sans-serif;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
}

.container {
  background: white;
  border-radius: 24px;
  padding: 50px 60px;
  box-shadow: 0 20px 60px rgba(0,0,0,0.3);
  max-width: 600px;
  width: 100%;
  text-align: center;
}

h1 {
  font-size: 32px;
  color: #333;
  margin-bottom: 8px;
}

.subtitle {
  color: #888;
  font-size: 14px;
  margin-bottom: 30px;
}

.input-group {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.input-group input {
  padding: 16px 20px;
  border: 2px solid #e0e0e0;
  border-radius: 12px;
  font-size: 16px;
  transition: all 0.3s;
  outline: none;
}

.input-group input:focus {
  border-color: #667eea;
  box-shadow: 0 0 0 4px rgba(102, 126, 234, 0.15);
}

.input-group button {
  padding: 16px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border: none;
  border-radius: 12px;
  font-size: 18px;
  font-weight: bold;
  cursor: pointer;
  transition: all 0.3s;
}

.input-group button:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: 0 8px 25px rgba(102, 126, 234, 0.4);
}

.input-group button:disabled {
  opacity: 0.7;
  cursor: not-allowed;
}

.result {
  margin-top: 24px;
  padding: 20px;
  background: #f8f9ff;
  border-radius: 12px;
  animation: fadeIn 0.5s ease;
}

.result label {
  font-size: 14px;
  color: #888;
  display: block;
  margin-bottom: 8px;
}

.result .short-url {
  font-size: 20px;
  color: #667eea;
  font-weight: bold;
  word-break: break-all;
  cursor: pointer;
  padding: 10px;
  background: white;
  border-radius: 8px;
  border: 2px dashed #667eea;
  transition: all 0.3s;
}

.result .short-url:hover {
  background: #667eea;
  color: white;
  border-color: #667eea;
}

.copy-btn {
  margin-top: 12px;
  padding: 10px 24px;
  background: #667eea;
  color: white;
  border: none;
  border-radius: 8px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s;
}

.copy-btn:hover {
  background: #5a6fd6;
  transform: scale(1.02);
}

.copy-btn.copied {
  background: #4caf50;
}

.error {
  color: #f44336;
  font-size: 14px;
  margin-top: 12px;
}

.footer {
  margin-top: 20px;
  font-size: 12px;
  color: #ccc;
}

@keyframes fadeIn {
  from { opacity: 0; transform: translateY(10px); }
  to { opacity: 1; transform: translateY(0); }
}
</style>
