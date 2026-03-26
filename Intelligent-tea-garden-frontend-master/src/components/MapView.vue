<template>
    <div class="map1" id="map"></div>
  </template>
  
  <script setup lang="ts">
  import { onMounted } from 'vue'
  import Map from '@arcgis/core/Map.js'
  import MapView from '@arcgis/core/views/MapView.js'
  
  const initMap = () => {
    const map = new Map({
      basemap: 'osm'
    })
  
    const view = new MapView({
      map,
      container: 'map',
      center: [23.7401, 114.5849],
      zoom: 13
    })

    setTimeout(() => {
    view.goTo({
      center: [104.061982, 30.577203],
      zoom: 30
    })
  }, 3000)
  }
  
  onMounted(() => {
    initMap()
  })
  </script>
  
  <style scoped>
  #map {
    width: 100%;
    height: 100%;
  }

  .map1 {
    width: 600px;
    height: 300px;
  }
  </style>