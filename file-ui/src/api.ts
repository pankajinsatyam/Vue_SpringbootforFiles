import type { FileItem } from './types'

export async function fetchFiles(): Promise<FileItem[]> {
  const response = await fetch('/files')
  return response.json()
}

export async function createFile(name: string): Promise<FileItem> {
  const response = await fetch('/files', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ name: name }),
  })
  return response.json()
}

export async function completeFile(id: number): Promise<FileItem> {
  const response = await fetch(`/files/${id}/done`, { method: 'PUT' })
  return response.json()
}

export async function deleteFile(id: number): Promise<FileItem> {
  const response = await fetch(`/files/${id}`, { method: 'DELETE' })
  return response.json()
}
