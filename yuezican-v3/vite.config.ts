import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import path from 'path'

export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      '@': path.resolve(__dirname, 'src')
    }
  },
  server: {
    port: 5173,
    proxy: {
      // forward /api requests to the Java backend running on 8030
      '/api': {
        target: 'http://localhost:8030',
        changeOrigin: true,
        secure: false
      }
    }
  }
})
