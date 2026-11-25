package defpackage;

import com.facebook.FacebookException;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.nio.charset.Charset;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.UnknownFieldException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lr6 implements vo00, sg5, ux9, ygc {
    public final /* synthetic */ byte b;

    public /* synthetic */ lr6(byte b) {
        this.b = b;
    }

    public static /* synthetic */ void f() {
        throw new KotlinNothingValueException();
    }

    public static void g(int i) {
        throw new UnknownFieldException(fbu.f(i, "An unknown field for index "));
    }

    public static /* synthetic */ void h(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    public static /* synthetic */ void i(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void k(String str) {
        throw new FacebookException(str);
    }

    public static /* synthetic */ void l(String str, Object obj, Object obj2) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void p() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.vo00
    public Object apply(Object obj) {
        ga8.b.getClass();
        return gr6.a.e((dr6) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // defpackage.ygc
    public void e(boolean z) {
        switch (this.b) {
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                y8c y8cVar = y8c.a;
                if (z) {
                    wv7.J();
                }
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                y8c y8cVar2 = y8c.a;
                if (z && !qp6.a.contains(eo1.class)) {
                    try {
                        avc.e.add(new do1());
                        avc.c();
                    } catch (Throwable th) {
                        qp6.a(eo1.class, th);
                        return;
                    }
                    break;
                }
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (!z) {
                    y8c y8cVar3 = y8c.a;
                } else {
                    y8c.l = true;
                }
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (!z) {
                    y8c y8cVar4 = y8c.a;
                } else {
                    y8c.m = true;
                }
                break;
            default:
                if (!z) {
                    y8c y8cVar5 = y8c.a;
                } else {
                    y8c.n = true;
                }
                break;
        }
    }

    @Override // defpackage.sg5
    public Object j(lxc lxcVar) {
        switch (this.b) {
            case 6:
                Set setD = lxcVar.d(ftr.a(vt2.class));
                s0f s0fVar = s0f.d;
                if (s0fVar == null) {
                    synchronized (s0f.class) {
                        try {
                            s0fVar = s0f.d;
                            if (s0fVar == null) {
                                s0fVar = new s0f((byte) 0);
                                s0f.d = s0fVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return new js8(setD, s0fVar);
            case 19:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 20:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 21:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                yvh yvhVar = ExecutorsRegistrar.a;
                return z810.INSTANCE;
        }
    }

    @Override // defpackage.ux9
    public float d(float f) {
        return f;
    }
}
