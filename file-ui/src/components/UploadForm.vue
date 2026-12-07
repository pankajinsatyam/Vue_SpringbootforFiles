<script setup lang="ts">
import { ref } from 'vue'

const fileName = ref('')

/*
define the bell
*/
  const emit = defineEmits<{
  add: [name: string]
}>()

function submit() {
  if (fileName.value.trim() === '') return
  emit('add', fileName.value.trim())
  fileName.value = ''
}
</script>

<template>
  <form @submit.prevent="submit">
    <input v-model="fileName" placeholder="File name, e.g. notes.txt" />
    <button type="submit">Add</button>
  </form>
</template>
