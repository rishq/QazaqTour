package defpackage;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g1b {
    public final int a;
    public final int b;
    public final long c;
    public final byte[] d;

    public g1b(int i, long j, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = bArr;
    }

    public static g1b a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new g1b(new byte[]{(byte) (str.charAt(0) - '0')}, 1, 1);
        }
        byte[] bytes = str.getBytes(k1b.d0);
        return new g1b(bytes, 1, bytes.length);
    }

    public static g1b b(String str) {
        byte[] bytes = str.concat(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(k1b.d0);
        return new g1b(bytes, 2, bytes.length);
    }

    public static g1b c(long j, ByteOrder byteOrder) {
        return d(new long[]{j}, byteOrder);
    }

    public static g1b d(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[k1b.U[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j : jArr) {
            byteBufferWrap.putInt((int) j);
        }
        return new g1b(byteBufferWrap.array(), 4, jArr.length);
    }

    public static g1b e(i1b[] i1bVarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[k1b.U[5] * i1bVarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (i1b i1bVar : i1bVarArr) {
            byteBufferWrap.putInt((int) i1bVar.a);
            byteBufferWrap.putInt((int) i1bVar.b);
        }
        return new g1b(byteBufferWrap.array(), 5, i1bVarArr.length);
    }

    public static g1b f(int i, ByteOrder byteOrder) {
        return g(new int[]{i}, byteOrder);
    }

    public static g1b g(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[k1b.U[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putShort((short) i);
        }
        return new g1b(byteBufferWrap.array(), 3, iArr.length);
    }

    public final double h(ByteOrder byteOrder) {
        Object objK = k(byteOrder);
        if (objK == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objK instanceof String) {
            return Double.parseDouble((String) objK);
        }
        if (objK instanceof long[]) {
            long[] jArr = (long[]) objK;
            if (jArr.length == 1) {
                return jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objK instanceof int[]) {
            int[] iArr = (int[]) objK;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objK instanceof double[]) {
            double[] dArr = (double[]) objK;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objK instanceof i1b[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        i1b[] i1bVarArr = (i1b[]) objK;
        if (i1bVarArr.length == 1) {
            return i1bVarArr[0].a();
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final int i(ByteOrder byteOrder) throws Throwable {
        Object objK = k(byteOrder);
        if (objK == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objK instanceof String) {
            return Integer.parseInt((String) objK);
        }
        if (objK instanceof long[]) {
            long[] jArr = (long[]) objK;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objK instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objK;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final String j(ByteOrder byteOrder) throws Throwable {
        Object objK = k(byteOrder);
        if (objK == null) {
            return null;
        }
        if (objK instanceof String) {
            return (String) objK;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (objK instanceof long[]) {
            long[] jArr = (long[]) objK;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objK instanceof int[]) {
            int[] iArr = (int[]) objK;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objK instanceof double[]) {
            double[] dArr = (double[]) objK;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(objK instanceof i1b[])) {
            return null;
        }
        i1b[] i1bVarArr = (i1b[]) objK;
        while (i < i1bVarArr.length) {
            sb.append(i1bVarArr[i].a);
            sb.append('/');
            sb.append(i1bVarArr[i].b);
            i++;
            if (i != i1bVarArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0037: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:56), block:B:18:0x0036 */
    /* JADX WARN: Type inference failed for: r1v10, types: [int[]] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int[]] */
    /* JADX WARN: Type inference failed for: r1v12, types: [i1b[]] */
    /* JADX WARN: Type inference failed for: r1v13, types: [double[]] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v15, types: [double[]] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int[]] */
    /* JADX WARN: Type inference failed for: r1v8, types: [long[]] */
    /* JADX WARN: Type inference failed for: r1v9, types: [i1b[]] */
    public final Serializable k(ByteOrder byteOrder) throws Throwable {
        Throwable th;
        e1b e1bVar;
        InputStream inputStream;
        byte b;
        ?? str;
        byte[] bArr = this.d;
        InputStream inputStream2 = null;
        try {
            try {
                e1bVar = new e1b(bArr);
                try {
                    e1bVar.d = byteOrder;
                    int i = this.a;
                    int length = 0;
                    int i2 = this.b;
                    switch (i) {
                        case 1:
                        case 6:
                            if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                String str2 = new String(bArr, k1b.d0);
                                try {
                                    e1bVar.close();
                                    return str2;
                                } catch (IOException e) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                    return str2;
                                }
                            }
                            str = new String(new char[]{(char) (b + 48)});
                            break;
                            break;
                        case 2:
                        case 7:
                            if (i2 >= k1b.V.length) {
                                int i3 = 0;
                                while (true) {
                                    byte[] bArr2 = k1b.V;
                                    if (i3 >= bArr2.length) {
                                        length = bArr2.length;
                                    } else if (bArr[i3] == bArr2[i3]) {
                                        i3++;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (length < i2) {
                                byte b2 = bArr[length];
                                if (b2 == 0) {
                                    str = sb.toString();
                                } else {
                                    if (b2 >= 32) {
                                        sb.append((char) b2);
                                    } else {
                                        sb.append('?');
                                    }
                                    length++;
                                }
                                break;
                            }
                            str = sb.toString();
                            break;
                        case 3:
                            str = new int[i2];
                            while (length < i2) {
                                str[length] = e1bVar.readUnsignedShort();
                                length++;
                            }
                            break;
                        case 4:
                            str = new long[i2];
                            while (length < i2) {
                                str[length] = ((long) e1bVar.readInt()) & 4294967295L;
                                length++;
                            }
                            break;
                        case 5:
                            str = new i1b[i2];
                            while (length < i2) {
                                str[length] = new i1b(((long) e1bVar.readInt()) & 4294967295L, 0, ((long) e1bVar.readInt()) & 4294967295L);
                                length++;
                            }
                            break;
                        case 8:
                            str = new int[i2];
                            while (length < i2) {
                                str[length] = e1bVar.readShort();
                                length++;
                            }
                            break;
                        case 9:
                            str = new int[i2];
                            while (length < i2) {
                                str[length] = e1bVar.readInt();
                                length++;
                            }
                            break;
                        case 10:
                            str = new i1b[i2];
                            while (length < i2) {
                                str[length] = new i1b(e1bVar.readInt(), 0, e1bVar.readInt());
                                length++;
                            }
                            break;
                        case 11:
                            str = new double[i2];
                            while (length < i2) {
                                str[length] = e1bVar.readFloat();
                                length++;
                            }
                            break;
                        case 12:
                            str = new double[i2];
                            while (length < i2) {
                                str[length] = e1bVar.readDouble();
                                length++;
                            }
                            break;
                        default:
                            try {
                                e1bVar.close();
                                return null;
                            } catch (IOException e2) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                return null;
                            }
                    }
                    try {
                        e1bVar.close();
                        return str;
                    } catch (IOException e3) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                        return str;
                    }
                } catch (IOException e4) {
                    e = e4;
                    Log.w("ExifInterface", "IOException occurred during reading a value", e);
                    if (e1bVar != null) {
                        try {
                            e1bVar.close();
                        } catch (IOException e5) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    throw th;
                }
                try {
                    inputStream2.close();
                    throw th;
                } catch (IOException e6) {
                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                    throw th;
                }
            }
        } catch (IOException e7) {
            e = e7;
            e1bVar = null;
        } catch (Throwable th3) {
            th = th3;
            if (inputStream2 != null) {
                throw th;
            }
            inputStream2.close();
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(k1b.T[this.a]);
        sb.append(", data length:");
        return d6e.q(sb, ")", this.d.length);
    }

    public g1b(byte[] bArr, int i, int i2) {
        this(i, -1L, i2, bArr);
    }
}
