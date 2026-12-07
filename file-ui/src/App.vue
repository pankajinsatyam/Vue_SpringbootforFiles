<script setup lang="ts">
import { ref, onMounted } from 'vue'
import FileList from './components/FileList.vue'
import UploadForm from './components/UploadForm.vue'
import type { FileItem } from './types'
import { fetchFiles, createFile, completeFile } from './api'

const files = ref<FileItem[]>([])

onMounted(async () => {
  files.value = await fetchFiles()
})

async function addFile(name: string) {
  const newFile = await createFile(name)
  files.value.push(newFile)
}

async function markDone(id: number) {
  const updated = await completeFile(id)
  const index = files.value.findIndex(f => f.id === id)
  if (index !== -1) {
    files.value[index] = updated
  }
}
</script>

<template>
  <h1>My File Manager</h1>
  <UploadForm @add="addFile" />
  <FileList :files="files" @done="markDone" />
</template>
