package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s7 extends o7 {
    public static s7 c;

    public final boolean E(int i) {
        if (i <= 0 || o().charAt(i - 1) == '\n') {
            return false;
        }
        return i == o().length() || o().charAt(i) == '\n';
    }

    @Override // defpackage.o7
    public final int[] e(int i) {
        int length = o().length();
        if (length <= 0 || i >= length) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < length && o().charAt(i) == '\n' && (o().charAt(i) == '\n' || (i != 0 && o().charAt(i - 1) != '\n'))) {
            i++;
        }
        if (i >= length) {
            return null;
        }
        int i2 = i + 1;
        while (i2 < length && !E(i2)) {
            i2++;
        }
        return j(i, i2);
    }

    @Override // defpackage.o7
    public final int[] w(int i) {
        int length = o().length();
        if (length <= 0 || i <= 0) {
            return null;
        }
        if (i > length) {
            i = length;
        }
        while (i > 0 && o().charAt(i - 1) == '\n' && !E(i)) {
            i--;
        }
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        while (i2 > 0 && (o().charAt(i2) == '\n' || (i2 != 0 && o().charAt(i2 - 1) != '\n'))) {
            i2--;
        }
        return j(i2, i);
    }
}
