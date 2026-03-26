<template>
  <!-- 灌溉水肥系统视角 SVG 地图 -->
  <div
    ref="containerRef"
    class="relative w-full h-full overflow-hidden select-none"
    style="background: radial-gradient(ellipse at 40% 40%, #0a1a2e 0%, #0a0b1a 100%);"
    @wheel.prevent="onWheel"
    @mousedown="onMouseDown"
    @mousemove="onMouseMove"
    @mouseup="onMouseUp"
    @mouseleave="onMouseUp"
    @dblclick="resetView"
  >
    <div
      class="absolute inset-0"
      :style="{ transform: `translate(${pan.x}px, ${pan.y}px) scale(${zoom})`, transformOrigin: '50% 50%', transition: isDragging ? 'none' : 'transform 0.15s ease' }"
    >
      <svg viewBox="0 0 1000 600" class="w-full h-full" style="min-width:900px;">
        <defs>
          <pattern id="grid2" width="40" height="40" patternUnits="userSpaceOnUse">
            <path d="M 40 0 L 0 0 0 40" fill="none" stroke="#0d1a2e" stroke-width="0.5"/>
          </pattern>
          <linearGradient id="pipeH" x1="0%" y1="0%" x2="100%" y2="0%">
            <stop offset="0%" stop-color="#165dff" stop-opacity="0.2"/>
            <stop offset="50%" stop-color="#165dff" stop-opacity="0.7"/>
            <stop offset="100%" stop-color="#165dff" stop-opacity="0.2"/>
          </linearGradient>
          <linearGradient id="pipeV" x1="0%" y1="0%" x2="0%" y2="100%">
            <stop offset="0%" stop-color="#165dff" stop-opacity="0.2"/>
            <stop offset="50%" stop-color="#165dff" stop-opacity="0.7"/>
            <stop offset="100%" stop-color="#165dff" stop-opacity="0.2"/>
          </linearGradient>
          <filter id="glow2">
            <feGaussianBlur stdDeviation="3" result="blur"/>
            <feMerge><feMergeNode in="blur"/><feMergeNode in="SourceGraphic"/></feMerge>
          </filter>
          <marker id="arrow" markerWidth="6" markerHeight="6" refX="3" refY="3" orient="auto">
            <path d="M0,0 L0,6 L6,3 z" fill="#165dff" opacity="0.8"/>
          </marker>
        </defs>

        <rect width="1000" height="600" fill="#080d1a"/>
        <rect width="1000" height="600" fill="url(#grid2)"/>

        <!-- 主管网 -->
        <!-- 主干管 横向 -->
        <rect x="80" y="195" width="840" height="10" rx="5" fill="url(#pipeH)" filter="url(#glow2)"/>
        <rect x="80" y="197" width="840" height="6" rx="3" fill="none" stroke="#165dff" stroke-width="0.8" opacity="0.5"/>
        <!-- 主干管 纵向 -->
        <rect x="195" y="80" width="10" height="440" rx="5" fill="url(#pipeV)" filter="url(#glow2)"/>
        <rect x="197" y="80" width="6" height="440" rx="3" fill="none" stroke="#165dff" stroke-width="0.8" opacity="0.5"/>
        <!-- 支管 -->
        <rect x="195" y="295" width="620" height="7" rx="3" fill="url(#pipeH)" opacity="0.7"/>
        <rect x="495" y="200" width="7" height="320" rx="3" fill="url(#pipeV)" opacity="0.7"/>
        <rect x="195" y="395" width="420" height="6" rx="3" fill="url(#pipeH)" opacity="0.6"/>
        <rect x="695" y="200" width="6" height="220" rx="3" fill="url(#pipeV)" opacity="0.6"/>

        <!-- 水流动画粒子 -->
        <circle r="3" fill="#38bdf8" opacity="0.8">
          <animateMotion dur="3s" repeatCount="indefinite" path="M80,200 L920,200"/>
        </circle>
        <circle r="2.5" fill="#38bdf8" opacity="0.6">
          <animateMotion dur="4s" repeatCount="indefinite" path="M200,80 L200,520"/>
        </circle>
        <circle r="2" fill="#60a5fa" opacity="0.5">
          <animateMotion dur="3.5s" repeatCount="indefinite" path="M200,300 L815,300"/>
        </circle>
        <circle r="2" fill="#60a5fa" opacity="0.5">
          <animateMotion dur="2.8s" repeatCount="indefinite" path="M500,200 L500,520"/>
        </circle>

        <!-- 水源水塔 -->
        <rect x="60" y="140" width="50" height="70" rx="6" fill="#0a1a3d" stroke="#165dff" stroke-width="2"/>
        <rect x="55" y="135" width="60" height="12" rx="3" fill="#0d2a5a" stroke="#165dff" stroke-width="1.5"/>
        <rect x="70" y="210" width="30" height="20" rx="2" fill="#0a1a3d" stroke="#165dff" stroke-width="1"/>
        <text x="85" y="180" text-anchor="middle" fill="#60a5fa" font-size="9" font-family="monospace">水塔</text>
        <text x="85" y="192" text-anchor="middle" fill="#38bdf8" font-size="10" font-family="monospace" font-weight="bold">{{ infraData.waterTower }}</text>

        <!-- 水泵 -->
        <circle cx="200" cy="200" r="16" fill="#0a1a3d" stroke="#165dff" stroke-width="2"/>
        <text x="200" y="196" text-anchor="middle" fill="#60a5fa" font-size="8" font-family="monospace">水泵</text>
        <text x="200" y="207" text-anchor="middle" :fill="infraData.pumpStatus === '停止' ? '#f87171' : '#38bdf8'" font-size="8.5" font-family="monospace">{{ infraData.pumpStatus }}</text>

        <!-- 水肥罐 -->
        <g transform="translate(820, 100)">
          <ellipse cx="0" cy="0" rx="35" ry="15" fill="#0d2a1a" stroke="#20c060" stroke-width="1.5"/>
          <rect x="-35" y="0" width="70" height="60" fill="#0d2a1a" stroke="#20c060" stroke-width="1.5"/>
          <ellipse cx="0" cy="60" rx="35" ry="15" fill="#0d2a1a" stroke="#20c060" stroke-width="1.5"/>
          <text x="0" y="28" text-anchor="middle" fill="#4ade80" font-size="9" font-family="monospace">水肥罐A</text>
          <text x="0" y="42" text-anchor="middle" fill="#38bdf8" font-size="10" font-family="monospace" font-weight="bold">{{ infraData.tankA }}</text>
        </g>
        <g transform="translate(900, 100)">
          <ellipse cx="0" cy="0" rx="30" ry="13" fill="#2a1a0d" stroke="#f59e0b" stroke-width="1.5"/>
          <rect x="-30" y="0" width="60" height="55" fill="#2a1a0d" stroke="#f59e0b" stroke-width="1.5"/>
          <ellipse cx="0" cy="55" rx="30" ry="13" fill="#2a1a0d" stroke="#f59e0b" stroke-width="1.5"/>
          <text x="0" y="25" text-anchor="middle" fill="#fbbf24" font-size="9" font-family="monospace">水肥罐B</text>
          <text x="0" y="40" text-anchor="middle" fill="#38bdf8" font-size="10" font-family="monospace" font-weight="bold">{{ infraData.tankB }}</text>
        </g>

        <!-- 过滤器 -->
        <rect x="280" y="188" width="28" height="24" rx="4" fill="#0a1a3d" stroke="#165dff" stroke-width="1.5"/>
        <line x1="284" y1="194" x2="304" y2="194" stroke="#38bdf8" stroke-width="1"/>
        <line x1="284" y1="198" x2="304" y2="198" stroke="#38bdf8" stroke-width="1"/>
        <line x1="284" y1="202" x2="304" y2="202" stroke="#38bdf8" stroke-width="1"/>
        <text x="294" y="222" text-anchor="middle" fill="#9ca3af" font-size="8" font-family="monospace">过滤器</text>

        <!-- 设备点位 -->
        <g v-for="device in devices" :key="device.id">
          <circle
            :cx="device.x" :cy="device.y" r="16"
            :fill="device.status === 'alarm' ? 'rgba(255,77,79,0.15)' : device.status === 'offline' ? 'rgba(100,100,100,0.1)' : 'rgba(22,93,255,0.12)'"
            :class="device.status === 'alarm' ? 'pulse-alarm' : device.status === 'online' ? 'pulse-online' : ''"
          />
          <circle
            :cx="device.x" :cy="device.y" r="10"
            :fill="device.status === 'alarm' ? '#3d0a0a' : device.status === 'offline' ? '#1a1a1a' : '#0a1a3d'"
            :stroke="device.status === 'alarm' ? '#ff4d4f' : device.status === 'offline' ? '#555' : '#165dff'"
            stroke-width="1.5"
            style="cursor:pointer"
            @click="$emit('device-click', device)"
            @mouseenter="$emit('device-hover', device)"
            @mouseleave="$emit('device-hover', null)"
          />
          <text
            :x="device.x" :y="device.y + 4"
            text-anchor="middle" font-size="8"
            :fill="device.status === 'alarm' ? '#ff4d4f' : device.status === 'offline' ? '#666' : '#60a5fa'"
            style="pointer-events:none"
          >{{ device.icon }}</text>

          <g v-if="showLabels && (zoom >= 0.8 || device.status === 'alarm')">
            <rect
              :x="device.x + 13" :y="device.y - 20"
              width="82" height="26"
              rx="4"
              fill="rgba(10,11,26,0.88)"
              :stroke="device.status === 'alarm' ? '#ff4d4f' : '#1d1f3d'"
              stroke-width="1"
            />
            <text :x="device.x + 17" :y="device.y - 9" font-size="8" fill="#9ca3af" font-family="monospace">{{ device.name }}</text>
            <text
              :x="device.x + 17" :y="device.y + 2"
              font-size="9" font-family="monospace" font-weight="bold"
              :fill="device.status === 'alarm' ? '#ff4d4f' : '#38bdf8'"
            >{{ device.value }}</text>
          </g>
        </g>

        <!-- 扫描线 -->
        <line x1="0" y1="0" x2="1000" y2="0" stroke="#165dff" stroke-width="0.8" opacity="0.25">
          <animateTransform attributeName="transform" type="translate" from="0,0" to="0,600" dur="5s" repeatCount="indefinite"/>
        </line>
      </svg>
    </div>
    <div class="absolute bottom-3 right-3 text-xs text-gray-500 font-mono">{{ Math.round(zoom * 100) }}% · 双击复位</div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const props = defineProps({
  devices: { type: Array, default: () => [] },
  showLabels: { type: Boolean, default: true },
  zoom: { type: Number, default: 1 },
  infraData: {
    type: Object,
    default: () => ({
      waterTower: '--',
      pumpStatus: '--',
      tankA: '--',
      tankB: '--'
    })
  }
})
const emit = defineEmits(['device-click', 'device-hover', 'update:zoom'])

const containerRef = ref(null)
const pan = ref({ x: 0, y: 0 })
const zoom = ref(1)
const isDragging = ref(false)
const dragStart = ref({ x: 0, y: 0 })
const panStart = ref({ x: 0, y: 0 })

const clampZoom = (v) => Math.min(3, Math.max(0.5, v))
const onWheel = (e) => { zoom.value = clampZoom(zoom.value * (e.deltaY > 0 ? 0.9 : 1.1)); emit('update:zoom', zoom.value) }
const onMouseDown = (e) => { isDragging.value = true; dragStart.value = { x: e.clientX, y: e.clientY }; panStart.value = { ...pan.value } }
const onMouseMove = (e) => { if (!isDragging.value) return; pan.value = { x: panStart.value.x + (e.clientX - dragStart.value.x), y: panStart.value.y + (e.clientY - dragStart.value.y) } }
const onMouseUp = () => { isDragging.value = false }
const resetView = () => { zoom.value = 1; pan.value = { x: 0, y: 0 }; emit('update:zoom', 1) }
</script>

<style scoped>
@keyframes pulseAlarm { 0%,100%{opacity:.15} 50%{opacity:.4} }
@keyframes pulseOnline { 0%,100%{opacity:.12} 50%{opacity:.25} }
.pulse-alarm { animation: pulseAlarm 1.2s ease-in-out infinite; }
.pulse-online { animation: pulseOnline 2.5s ease-in-out infinite; }
</style>
