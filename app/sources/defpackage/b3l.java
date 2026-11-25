package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b3l extends mb3 {
    public static final b3l g;
    public static final b3l h;
    public final boolean f;

    static {
        b3l b3lVar = new b3l(new int[]{2, 4, 0}, false);
        g = b3lVar;
        int i = b3lVar.c;
        int i2 = b3lVar.b;
        h = (i2 == 1 && i == 9) ? new b3l(new int[]{2, 0, 0}, false) : new b3l(new int[]{i2, i + 1, 0}, false);
        new b3l(new int[0], false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3l(int[] iArr, boolean z) {
        super(Arrays.copyOf(iArr, iArr.length));
        iArr.getClass();
        this.f = z;
    }

    public final boolean b(b3l b3lVar) {
        b3lVar.getClass();
        b3l b3lVarD = b3lVar.d(this.f);
        int i = this.c;
        boolean z = false;
        int i2 = this.b;
        if ((i2 == 1 && i == 0) || i2 == 0) {
            return false;
        }
        int i3 = b3lVarD.b;
        if (i2 > i3 || (i2 >= i3 && i > b3lVarD.c)) {
            z = true;
        }
        return !z;
    }

    public final boolean c() {
        return this.f;
    }

    public final b3l d(boolean z) {
        b3l b3lVar = z ? g : h;
        int i = b3lVar.b;
        int i2 = this.b;
        return (i <= i2 && (i < i2 || b3lVar.c <= this.c)) ? this : b3lVar;
    }

    public b3l(int... iArr) {
        this(iArr, false);
    }
}
