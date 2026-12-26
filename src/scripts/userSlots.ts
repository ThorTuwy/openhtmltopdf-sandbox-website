const SLOT_KEY_PREFIX = 'openhtmltopdf-user-slot-';

export const USER_SLOT_COUNT = 3;
export const DEFAULT_USER_SLOT_CONTENT = 'This is a save slot, all content here will be save locally in your browser storage';

const readStorage = (key: string) => {
	try {
		return localStorage.getItem(key);
	} catch {
		return null;
	}
};

const writeStorage = (key: string, value: string) => {
	try {
		localStorage.setItem(key, value);
	} catch {}
};

const slotKey = (index: number) => `${SLOT_KEY_PREFIX}${index + 1}`;

export function readUserSlot(index: number): string | null {
	return readStorage(slotKey(index));
}

export function saveUserSlot(index: number, html: string) {
	writeStorage(slotKey(index), html);
}
