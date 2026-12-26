import type { EditorView } from '@codemirror/view';

let editorView: EditorView | null = null;

export function registerEditorView(view: EditorView) {
	editorView = view;
}

export function getEditorHtml(): string {
	return editorView?.state.doc.toString() ?? '';
}
