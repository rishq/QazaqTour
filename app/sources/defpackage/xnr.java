package defpackage;

import ch.qos.logback.core.joran.action.Action;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xnr implements ggn {
    public static final Charset e = Charset.forName("UTF-8");
    public static final evc f;
    public static final evc g;
    public static final d9h h;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final ynr d = new ynr(this);

    static {
        p82 p82VarB = p82.b();
        p82VarB.a = (byte) 1;
        f = new evc(Action.KEY_ATTRIBUTE, u.x(u.v(qnr.class, p82VarB.a())));
        p82 p82VarB2 = p82.b();
        p82VarB2.a = (byte) 2;
        g = new evc("value", u.x(u.v(qnr.class, p82VarB2.a())));
        h = new d9h((byte) 1);
    }

    public xnr(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2) {
        this.a = byteArrayOutputStream;
        this.b = map;
        this.c = map2;
    }

    public static int k(evc evcVar) {
        qnr qnrVar = (qnr) ((Annotation) evcVar.b.get(qnr.class));
        if (qnrVar != null) {
            return qnrVar.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    @Override // defpackage.ggn
    public final ggn a(evc evcVar, Object obj) {
        i(evcVar, obj, true);
        return this;
    }

    public final void b(evc evcVar, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return;
        }
        l((k(evcVar) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(evc evcVar, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        qnr qnrVar = (qnr) ((Annotation) evcVar.b.get(qnr.class));
        if (qnrVar == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        int i2 = wnr.a[qnrVar.intEncoding().ordinal()];
        if (i2 == 1) {
            l(qnrVar.tag() << 3);
            l(i);
        } else if (i2 == 2) {
            l(qnrVar.tag() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (i2 != 3) {
                return;
            }
            l((qnrVar.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    @Override // defpackage.ggn
    public final ggn d(evc evcVar, boolean z) {
        c(evcVar, z ? 1 : 0, true);
        return this;
    }

    @Override // defpackage.ggn
    public final ggn e(evc evcVar, int i) {
        c(evcVar, i, true);
        return this;
    }

    @Override // defpackage.ggn
    public final ggn f(evc evcVar, double d) throws IOException {
        b(evcVar, d, true);
        return this;
    }

    @Override // defpackage.ggn
    public final ggn g(evc evcVar, long j) throws IOException {
        h(evcVar, j, true);
        return this;
    }

    public final void h(evc evcVar, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return;
        }
        qnr qnrVar = (qnr) ((Annotation) evcVar.b.get(qnr.class));
        if (qnrVar == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        int i = wnr.a[qnrVar.intEncoding().ordinal()];
        if (i == 1) {
            l(qnrVar.tag() << 3);
            m(j);
        } else if (i == 2) {
            l(qnrVar.tag() << 3);
            m((j >> 63) ^ (j << 1));
        } else {
            if (i != 3) {
                return;
            }
            l((qnrVar.tag() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void i(evc evcVar, Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return;
            }
            l((k(evcVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(e);
            l(bytes.length);
            this.a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                i(evcVar, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                j(h, evcVar, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            b(evcVar, ((Double) obj).doubleValue(), z);
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z && fFloatValue == 0.0f) {
                return;
            }
            l((k(evcVar) << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            h(evcVar, ((Number) obj).longValue(), z);
            return;
        }
        if (obj instanceof Boolean) {
            c(evcVar, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return;
            }
            l((k(evcVar) << 3) | 2);
            l(bArr.length);
            this.a.write(bArr);
            return;
        }
        fgn fgnVar = (fgn) this.b.get(obj.getClass());
        if (fgnVar != null) {
            j(fgnVar, evcVar, obj, z);
            return;
        }
        cc20 cc20Var = (cc20) this.c.get(obj.getClass());
        if (cc20Var != null) {
            ynr ynrVar = this.d;
            ynrVar.a = false;
            ynrVar.c = evcVar;
            ynrVar.b = z;
            cc20Var.a(obj, ynrVar);
            return;
        }
        if (obj instanceof inr) {
            c(evcVar, ((inr) obj).getNumber(), true);
        } else if (obj instanceof Enum) {
            c(evcVar, ((Enum) obj).ordinal(), true);
        } else {
            j(szr.d, evcVar, obj, z);
        }
    }

    public final void j(fgn fgnVar, evc evcVar, Object obj, boolean z) throws IOException {
        x6i x6iVar = new x6i();
        x6iVar.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = x6iVar;
            try {
                fgnVar.a(obj, this);
                this.a = outputStream;
                long j = x6iVar.b;
                x6iVar.close();
                if (z && j == 0) {
                    return;
                }
                l((k(evcVar) << 3) | 2);
                m(j);
                fgnVar.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                x6iVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void l(int i) throws IOException {
        while (true) {
            long j = i & (-128);
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i & ModuleDescriptor.MODULE_VERSION);
                return;
            } else {
                outputStream.write((i & ModuleDescriptor.MODULE_VERSION) | 128);
                i >>>= 7;
            }
        }
    }

    public final void m(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & ModuleDescriptor.MODULE_VERSION);
                return;
            } else {
                outputStream.write((((int) j) & ModuleDescriptor.MODULE_VERSION) | 128);
                j >>>= 7;
            }
        }
    }
}
