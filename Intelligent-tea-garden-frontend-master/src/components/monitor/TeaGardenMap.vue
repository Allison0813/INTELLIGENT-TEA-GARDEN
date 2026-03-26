<template>
  <!-- 茶园全景视角 SVG 地图 -->
  <div
    ref="containerRef"
    class="relative w-full h-full overflow-hidden select-none"
    style="background: radial-gradient(ellipse at 50% 60%, #0d2a1a 0%, #0a0b1a 100%);"
    @wheel.prevent="onWheel"
    @mousedown="onMouseDown"
    @mousemove="onMouseMove"
    @mouseup="onMouseUp"
    @mouseleave="onMouseUp"
    @dblclick="resetView"
  >
    <!-- 变换层 -->
    <div
      class="absolute inset-0"
      :style="{ transform: `translate(${pan.x}px, ${pan.y}px) scale(${zoom})`, transformOrigin: '50% 50%', transition: isDragging ? 'none' : 'transform 0.15s ease' }"
    >
      <!-- SVG 底图 -->
      <svg viewBox="0 0 1000 600" class="w-full h-full" style="min-width:900px;">
        <!-- 背景网格 -->
        <defs>
          <pattern id="grid1" width="40" height="40" patternUnits="userSpaceOnUse">
            <path d="M 40 0 L 0 0 0 40" fill="none" stroke="#1a2a1a" stroke-width="0.5"/>
          </pattern>
          <radialGradient id="fieldGrad" cx="50%" cy="60%" r="55%">
            <stop offset="0%" stop-color="#0d3320"/>
            <stop offset="100%" stop-color="#071a0e"/>
          </radialGradient>
          <filter id="glow">
            <feGaussianBlur stdDeviation="3" result="blur"/>
            <feMerge><feMergeNode in="blur"/><feMergeNode in="SourceGraphic"/></feMerge>
          </filter>
          <filter id="glowStrong">
            <feGaussianBlur stdDeviation="5" result="blur"/>
            <feMerge><feMergeNode in="blur"/><feMergeNode in="SourceGraphic"/></feMerge>
          </filter>
        </defs>

        <rect width="1000" height="600" fill="url(#fieldGrad)"/>
        <rect width="1000" height="600" fill="url(#grid1)"/>

        <!-- 茶园地块 - 梯田效果 -->
        <g opacity="0.7">
          <!-- 地块1 -->
          <ellipse cx="300" cy="320" rx="180" ry="80" fill="#0d4a20" stroke="#1a6b30" stroke-width="1.5"/>
          <ellipse cx="300" cy="310" rx="160" ry="65" fill="#0f5a26" stroke="#1d7a35" stroke-width="1"/>
          <ellipse cx="300" cy="300" rx="140" ry="52" fill="#115e28" stroke="#20823a" stroke-width="0.8"/>
          <!-- 茶行线 -->
          <g stroke="#1a7030" stroke-width="0.6" opacity="0.6">
            <line x1="160" y1="300" x2="440" y2="300"/>
            <line x1="155" y1="310" x2="445" y2="310"/>
            <line x1="150" y1="320" x2="450" y2="320"/>
            <line x1="155" y1="330" x2="445" y2="330"/>
            <line x1="160" y1="340" x2="440" y2="340"/>
          </g>
          <!-- 地块2 -->
          <ellipse cx="680" cy="280" rx="200" ry="90" fill="#0d4a20" stroke="#1a6b30" stroke-width="1.5"/>
          <ellipse cx="680" cy="268" rx="178" ry="74" fill="#0f5a26" stroke="#1d7a35" stroke-width="1"/>
          <ellipse cx="680" cy="258" rx="155" ry="60" fill="#115e28" stroke="#20823a" stroke-width="0.8"/>
          <g stroke="#1a7030" stroke-width="0.6" opacity="0.6">
            <line x1="480" y1="258" x2="880" y2="258"/>
            <line x1="475" y1="268" x2="885" y2="268"/>
            <line x1="470" y1="278" x2="890" y2="278"/>
            <line x1="475" y1="288" x2="885" y2="288"/>
            <line x1="480" y1="298" x2="880" y2="298"/>
          </g>
          <!-- 地块3 小 -->
          <ellipse cx="500" cy="460" rx="130" ry="55" fill="#0d4a20" stroke="#1a6b30" stroke-width="1.2"/>
          <ellipse cx="500" cy="452" rx="110" ry="44" fill="#0f5a26" stroke="#1d7a35" stroke-width="0.8"/>
          <g stroke="#1a7030" stroke-width="0.5" opacity="0.5">
            <line x1="375" y1="452" x2="625" y2="452"/>
            <line x1="370" y1="462" x2="630" y2="462"/>
          </g>
        </g>

        <!-- 道路 -->
        <g stroke="#1e3a2a" stroke-width="8" fill="none" opacity="0.8">
          <path d="M 0 400 Q 200 380 500 390 Q 750 400 1000 380"/>
          <path d="M 500 0 Q 490 200 500 390"/>
        </g>
        <g stroke="#243d2e" stroke-width="3" fill="none" opacity="0.5" stroke-dasharray="12,8">
          <path d="M 0 400 Q 200 380 500 390 Q 750 400 1000 380"/>
          <path d="M 500 0 Q 490 200 500 390"/>
        </g>

        <!-- 水源/水塘 -->
        <ellipse cx="120" cy="180" rx="60" ry="35" fill="#0a2a4a" stroke="#165dff" stroke-width="1.5" opacity="0.8"/>
        <ellipse cx="120" cy="178" rx="50" ry="28" fill="#0d3560" stroke="#2a7fff" stroke-width="0.8" opacity="0.6"/>
        <text x="120" y="183" text-anchor="middle" fill="#60a5fa" font-size="10" font-family="monospace">水源</text>

        <!-- 设备点位 -->
        <g v-for="device in devices" :key="device.id">
          <!-- 点位光晕 -->
          <circle
            :cx="device.x" :cy="device.y" r="18"
            :fill="device.status === 'alarm' ? 'rgba(255,77,79,0.15)' : device.status === 'offline' ? 'rgba(100,100,100,0.1)' : 'rgba(22,93,255,0.12)'"
            :class="device.status === 'alarm' ? 'pulse-alarm' : device.status === 'online' ? 'pulse-online' : ''"
          />
          <!-- 点位图标背景 -->
          <circle
            :cx="device.x" :cy="device.y" r="11"
            :fill="device.status === 'alarm' ? '#3d0a0a' : device.status === 'offline' ? '#1a1a1a' : '#0a1a3d'"
            :stroke="device.status === 'alarm' ? '#ff4d4f' : device.status === 'offline' ? '#555' : '#165dff'"
            stroke-width="1.5"
            style="cursor:pointer"
            @click="$emit('device-click', device)"
            @mouseenter="$emit('device-hover', device)"
            @mouseleave="$emit('device-hover', null)"
          />
          <!-- 图标文字 -->
          <text
            :x="device.x" :y="device.y + 4"
            text-anchor="middle" font-size="9"
            :fill="device.status === 'alarm' ? '#ff4d4f' : device.status === 'offline' ? '#666' : '#60a5fa'"
            style="pointer-events:none"
          >{{ device.icon }}</text>

          <!-- 数据标签 (zoom >= 0.8 时显示全部，否则只显示告警) -->
          <g v-if="showLabels && (zoom >= 0.8 || device.status === 'alarm')">
            <rect
              :x="device.x + 14" :y="device.y - 22"
              :width="device.status === 'alarm' ? 88 : 80" height="28"
              rx="4"
              fill="rgba(10,11,26,0.88)"
              :stroke="device.status === 'alarm' ? '#ff4d4f' : '#1d1f3d'"
              stroke-width="1"
            />
            <text :x="device.x + 18" :y="device.y - 10" font-size="8.5" fill="#9ca3af" font-family="monospace">{{ device.name }}</text>
            <text
              :x="device.x + 18" :y="device.y + 2"
              font-size="9.5" font-family="monospace" font-weight="bold"
              :fill="device.status === 'alarm' ? '#ff4d4f' : '#38bdf8'"
            >{{ device.value }}</text>
          </g>
        </g>

        <!-- 扫描线动画 -->
        <line x1="0" y1="0" x2="1000" y2="0" stroke="#165dff" stroke-width="1" opacity="0.3">
          <animateTransform attributeName="transform" type="translate" from="0,0" to="0,600" dur="4s" repeatCount="indefinite"/>
        </line>
      </svg>
    </div>

    <!-- 缩放提示 -->
    <div class="absolute bottom-3 right-3 text-xs text-gray-500 font-mono">{{ Math.round(zoom * 100) }}% · 双击复位</div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const props = defineProps({
  devices: { type: Array, default: () => [] },
  showLabels: { type: Boolean, default: true },
  zoom: { type: Number, default: 1 }
})
const emit = defineEmits(['device-click', 'device-hover', 'update:zoom'])

const containerRef = ref(null)
const pan = ref({ x: 0, y: 0 })
const zoom = ref(1)
const isDragging = ref(false)
const dragStart = ref({ x: 0, y: 0 })
const panStart = ref({ x: 0, y: 0 })

const clampZoom = (v) => Math.min(3, Math.max(0.5, v))

const onWheel = (e) => {
  const delta = e.deltaY > 0 ? 0.9 : 1.1
  zoom.value = clampZoom(zoom.value * delta)
  emit('update:zoom', zoom.value)
}
const onMouseDown = (e) => {
  isDragging.value = true
  dragStart.value = { x: e.clientX, y: e.clientY }
  panStart.value = { ...pan.value }
}
const onMouseMove = (e) => {
  if (!isDragging.value) return
  pan.value = {
    x: panStart.value.x + (e.clientX - dragStart.value.x),
    y: panStart.value.y + (e.clientY - dragStart.value.y)
  }
}
const onMouseUp = () => { isDragging.value = false }
const resetView = () => {
  zoom.value = 1
  pan.value = { x: 0, y: 0 }
  emit('update:zoom', 1)
}
</script>

<style scoped>
@keyframes pulseAlarm {
  0%, 100% { opacity: 0.15; r: 18; }
  50% { opacity: 0.4; r: 22; }
}
@keyframes pulseOnline {
  0%, 100% { opacity: 0.12; }
  50% { opacity: 0.25; }
}
.pulse-alarm { animation: pulseAlarm 1.2s ease-in-out infinite; }
.pulse-online { animation: pulseOnline 2.5s ease-in-out infinite; }
</style>
