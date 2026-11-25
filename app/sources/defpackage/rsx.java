package defpackage;

import android.database.Cursor;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rsx extends tsx {
    public int[] e;
    public long[] f;
    public double[] g;
    public String[] h;
    public byte[][] i;
    public Cursor j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rsx(q0e q0eVar, String str) {
        super(q0eVar, str);
        q0eVar.getClass();
        str.getClass();
        this.e = new int[0];
        this.f = new long[0];
        this.g = new double[0];
        this.h = new String[0];
        this.i = new byte[0][];
    }

    public static void e(Cursor cursor, int i) {
        if (i < 0 || i >= cursor.getColumnCount()) {
            szi.a0(25, "column index out of range");
            throw null;
        }
    }

    @Override // defpackage.ufu
    public final void I(int i, String str) {
        str.getClass();
        a();
        b(3, i);
        this.e[i] = 3;
        this.h[i] = str;
    }

    @Override // defpackage.ufu
    public final String Q0(int i) {
        a();
        Cursor cursorF = f();
        e(cursorF, i);
        String string = cursorF.getString(i);
        string.getClass();
        return string;
    }

    public final void b(int i, int i2) {
        int i3 = i2 + 1;
        int[] iArr = this.e;
        if (iArr.length < i3) {
            this.e = Arrays.copyOf(iArr, i3);
        }
        if (i == 1) {
            long[] jArr = this.f;
            if (jArr.length < i3) {
                this.f = Arrays.copyOf(jArr, i3);
                return;
            }
            return;
        }
        if (i == 2) {
            double[] dArr = this.g;
            if (dArr.length < i3) {
                this.g = Arrays.copyOf(dArr, i3);
                return;
            }
            return;
        }
        if (i == 3) {
            String[] strArr = this.h;
            if (strArr.length < i3) {
                this.h = (String[]) Arrays.copyOf(strArr, i3);
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        byte[][] bArr = this.i;
        if (bArr.length < i3) {
            this.i = (byte[][]) Arrays.copyOf(bArr, i3);
        }
    }

    public final void c() {
        if (this.j == null) {
            this.j = this.b.o(new swf((Object) this, (byte) 24));
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.d) {
            v();
            reset();
        }
        this.d = true;
    }

    @Override // defpackage.ufu
    public final void d0(byte[] bArr) {
        a();
        b(4, 10);
        this.e[10] = 4;
        this.i[10] = bArr;
    }

    public final Cursor f() {
        Cursor cursor = this.j;
        if (cursor != null) {
            return cursor;
        }
        szi.a0(21, "no row");
        throw null;
    }

    @Override // defpackage.ufu
    public final boolean g1() {
        a();
        c();
        Cursor cursor = this.j;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        k530.f("Required value was null.");
        return false;
    }

    @Override // defpackage.ufu
    public final byte[] getBlob(int i) {
        a();
        Cursor cursorF = f();
        e(cursorF, i);
        byte[] blob = cursorF.getBlob(i);
        blob.getClass();
        return blob;
    }

    @Override // defpackage.ufu
    public final int getColumnCount() {
        a();
        c();
        Cursor cursor = this.j;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // defpackage.ufu
    public final String getColumnName(int i) {
        a();
        c();
        Cursor cursor = this.j;
        if (cursor == null) {
            k530.f("Required value was null.");
            return null;
        }
        e(cursor, i);
        String columnName = cursor.getColumnName(i);
        columnName.getClass();
        return columnName;
    }

    @Override // defpackage.ufu
    public final double getDouble(int i) {
        a();
        Cursor cursorF = f();
        e(cursorF, i);
        return cursorF.getDouble(i);
    }

    @Override // defpackage.ufu
    public final long getLong(int i) {
        a();
        Cursor cursorF = f();
        e(cursorF, i);
        return cursorF.getLong(i);
    }

    @Override // defpackage.ufu
    public final boolean isNull(int i) {
        a();
        Cursor cursorF = f();
        e(cursorF, i);
        return cursorF.isNull(i);
    }

    @Override // defpackage.ufu
    public final void p(int i, long j) {
        a();
        b(1, i);
        this.e[i] = 1;
        this.f[i] = j;
    }

    @Override // defpackage.tsx, defpackage.ufu
    public final void reset() {
        a();
        Cursor cursor = this.j;
        if (cursor != null) {
            cursor.close();
        }
        this.j = null;
    }

    @Override // defpackage.ufu
    public final void s(double d, int i) {
        a();
        b(2, i);
        this.e[i] = 2;
        this.g[i] = d;
    }

    @Override // defpackage.ufu
    public final void t(int i) {
        a();
        b(5, i);
        this.e[i] = 5;
    }

    @Override // defpackage.tsx, defpackage.ufu
    public final void v() {
        a();
        this.e = new int[0];
        this.f = new long[0];
        this.g = new double[0];
        this.h = new String[0];
        this.i = new byte[0][];
    }
}
