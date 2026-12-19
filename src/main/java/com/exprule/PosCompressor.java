package com.exprule;

final class PosCompressor{
	private static final int BITS = 5;
	private static final int MASK = (1 << BITS) - 1; // 0x1F
	private static final int OFFSET = 8;

	public static short compress(int x, int y, int z) {
		int va = x + OFFSET;
		int vb = y + OFFSET;
		int vc = z + OFFSET;
		return (short) ((va << (BITS * 2)) | (vb << BITS) | vc);
	}

	public static int getX(short pos) {
		return ((pos >>> (BITS * 2)) & MASK) - OFFSET;
	}

	public static int getY(short pos) {
		return ((pos >>> BITS) & MASK) - OFFSET;
	}

	public static int getZ(short pos) {
		return (pos & MASK) - OFFSET;
	}
}