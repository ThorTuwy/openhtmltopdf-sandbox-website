import type { EditorView } from '@codemirror/view';

let editorView: EditorView | null = null;
let activeExampleName = '';

export function registerEditorView(view: EditorView) {
	editorView = view;
}

export function setActiveExample(name: string) {
	activeExampleName = name;
}

export function getEditorHtml(): string {
	return editorView?.state.doc.toString() ?? '';
}

export function getActiveExampleName(): string {
	return activeExampleName;
}
