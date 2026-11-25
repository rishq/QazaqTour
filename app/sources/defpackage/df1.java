package defpackage;

import android.graphics.RenderEffect;
import androidx.compose.runtime.b;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class df1 implements bf1, rb1, mlh {
    public final /* synthetic */ byte b;
    public Object c;

    public df1(byte b) {
        this.b = b;
        switch (b) {
            case 5:
                break;
            case 6:
                this.c = b.d(Boolean.FALSE, vlf.t);
                break;
            default:
                this.c = new ArrayList();
                break;
        }
    }

    public static /* synthetic */ void g0(int i) {
        String str = i != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 1 ? 3 : 2];
        if (i != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i == 1) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // defpackage.mlh
    public llh L(jn4 jn4Var) {
        return null;
    }

    @Override // defpackage.mlh
    public void R(Object obj) {
        if (obj instanceof String) {
            ((ArrayList) this.c).add((String) obj);
        }
    }

    @Override // defpackage.rb1
    public List d0() {
        return (List) this.c;
    }

    @Override // defpackage.rb1
    public boolean f0() {
        List list = (List) this.c;
        return list.isEmpty() || (list.size() == 1 && ((iih) list.get(0)).c());
    }

    @Override // defpackage.bf1
    public zg1 getAnnotations() {
        zg1 zg1Var = (zg1) this.c;
        if (zg1Var != null) {
            return zg1Var;
        }
        g0(1);
        throw null;
    }

    public RenderEffect h0() {
        RenderEffect renderEffect = (RenderEffect) this.c;
        if (renderEffect != null) {
            return renderEffect;
        }
        RenderEffect renderEffectI0 = i0();
        this.c = renderEffectI0;
        return renderEffectI0;
    }

    public abstract RenderEffect i0();

    public abstract Object j0();

    public abstract Object k0();

    @Override // defpackage.mlh
    public void l() {
        o0((String[]) ((ArrayList) this.c).toArray(new String[0]));
    }

    public abstract void l0(Object obj);

    public abstract void o0(String[] strArr);

    public String toString() {
        switch (this.b) {
            case 1:
                StringBuilder sb = new StringBuilder();
                List list = (List) this.c;
                if (!list.isEmpty()) {
                    sb.append("values=");
                    sb.append(Arrays.toString(list.toArray()));
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void n0() {
    }

    @Override // defpackage.mlh
    public void c0(mn4 mn4Var) {
    }

    public void m0(pp00 pp00Var) {
    }

    public df1(zg1 zg1Var) {
        this.b = (byte) 0;
        if (zg1Var != null) {
            this.c = zg1Var;
        } else {
            g0(0);
            throw null;
        }
    }

    public df1(Duration duration, int i) {
        this.b = (byte) 2;
        if ((i & 1) != 0) {
            duration = Duration.ZERO;
            duration.getClass();
        }
        this.c = duration;
    }

    public /* synthetic */ df1(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.mlh
    public void D(jn4 jn4Var, ckl cklVar) {
    }
}
