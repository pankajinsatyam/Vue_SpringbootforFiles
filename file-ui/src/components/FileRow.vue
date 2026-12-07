<script setup lang="ts">
import type { FileItem } from '../types'

defineProps<{
  file: FileItem
}>()

const emit = defineEmits<{
  done: [id: number]
}>()
</script>

<template>
  <li>
    {{ file.name }} — {{ file.status }}
    <button v-if="file.status === 'PENDING'" @click="emit('done', file.id)">
      Mark done
    </button>
  </li>
</template>
