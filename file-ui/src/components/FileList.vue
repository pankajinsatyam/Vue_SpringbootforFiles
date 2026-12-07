<script setup lang="ts">
import FileRow from './FileRow.vue'
import type { FileItem } from '../types'

defineProps<{
  files: FileItem[]
}>()

const emit = defineEmits<{
  done: [id: number]
}>()
</script>

<template>
  <ul>
    <FileRow
      v-for="file in files"
      :key="file.id"
      :file="file"
      @done="emit('done', $event)"
    />
  </ul>
</template>
