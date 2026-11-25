package io.netty.buffer;

import defpackage.k530;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
final class IntPriorityQueue {
    public static final int NO_VALUE = -1;
    private int[] array = new int[9];
    private int size;

    private void lift(int i) {
        while (i > 1) {
            int i2 = i >> 1;
            if (!subord(i2, i)) {
                return;
            }
            swap(i, i2);
            i = i2;
        }
    }

    private void sink(int i) {
        while (true) {
            int i2 = i << 1;
            int i3 = this.size;
            if (i2 > i3) {
                return;
            }
            if (i2 < i3) {
                int i4 = i2 + 1;
                if (subord(i2, i4)) {
                    i2 = i4;
                }
            }
            if (!subord(i, i2)) {
                return;
            }
            swap(i, i2);
            i = i2;
        }
    }

    private boolean subord(int i, int i2) {
        int[] iArr = this.array;
        return iArr[i] > iArr[i2];
    }

    private void swap(int i, int i2) {
        int[] iArr = this.array;
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public void offer(int i) {
        if (i == -1) {
            k530.l("The NO_VALUE (-1) cannot be added to the queue.");
            return;
        }
        int i2 = this.size + 1;
        this.size = i2;
        int[] iArrCopyOf = this.array;
        if (i2 == iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, ((iArrCopyOf.length - 1) * 2) + 1);
            this.array = iArrCopyOf;
        }
        int i3 = this.size;
        iArrCopyOf[i3] = i;
        lift(i3);
    }

    public int peek() {
        if (this.size == 0) {
            return -1;
        }
        return this.array[1];
    }

    public int poll() {
        int i = this.size;
        if (i == 0) {
            return -1;
        }
        int[] iArr = this.array;
        int i2 = iArr[1];
        iArr[1] = iArr[i];
        iArr[i] = 0;
        this.size = i - 1;
        sink(1);
        return i2;
    }

    public void remove(int i) {
        int i2 = 1;
        while (true) {
            int i3 = this.size;
            if (i2 > i3) {
                return;
            }
            int[] iArr = this.array;
            if (iArr[i2] == i) {
                this.size = i3 - 1;
                iArr[i2] = iArr[i3];
                lift(i2);
                sink(i2);
                return;
            }
            i2++;
        }
    }
}
