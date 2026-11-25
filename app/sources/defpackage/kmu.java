package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.provider.Settings;
import androidx.media3.common.a;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.tasks.Task;
import com.userleap.internal.data.ReplayRequest;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kmu implements iox, e710, ui30, zr30, jx30, uh60, b260, wk6, a350 {
    public static final /* synthetic */ kmu c = new kmu((byte) 15);
    public final /* synthetic */ byte b;

    public kmu(sju sjuVar) {
        this.b = (byte) 2;
    }

    public static xks j(Context context) {
        if (context != null) {
            Matrix matrix = ib20.a;
            if (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f) {
                return xks.REDUCED_MOTION;
            }
        }
        return xks.STANDARD_MOTION;
    }

    public static w820 k(w820 w820Var, jb jbVar) {
        w820Var.getClass();
        return w820.c(w820Var, null, null, null, null, false, 0, null, jbVar, null, null, 895);
    }

    public static w820 m(w820 w820Var, xow xowVar) {
        w820Var.getClass();
        xowVar.getClass();
        return w820.c(w820Var, null, null, null, null, false, 0, null, null, xowVar, null, 767);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean n(int i, byte[] bArr) {
        int iA;
        int i2 = 0;
        while (i2 < i && bArr[i2] >= 0) {
            i2++;
        }
        if (i2 >= i) {
            iA = 0;
            break;
        }
        while (true) {
            if (i2 >= i) {
                iA = 0;
                break;
            }
            int i3 = i2 + 1;
            iA = bArr[i2];
            if (iA < 0) {
                if (iA >= -32) {
                    if (iA >= -16) {
                        if (i3 < i - 2) {
                            int i4 = i2 + 2;
                            int i5 = bArr[i3];
                            if (i5 <= -65) {
                                if ((((i5 + SyslogConstants.LOG_ALERT) + (iA << 28)) >> 30) == 0) {
                                    int i6 = i2 + 3;
                                    if (bArr[i4] <= -65) {
                                        i2 += 4;
                                        if (bArr[i6] > -65) {
                                        }
                                    }
                                }
                            }
                            iA = -1;
                            break;
                        }
                        iA = sr50.a(bArr, i3, i);
                        break;
                    }
                    if (i3 < i - 1) {
                        int i7 = i2 + 2;
                        char c2 = bArr[i3];
                        if (c2 <= -65 && ((iA != -32 || c2 >= -96) && (iA != -19 || c2 < -96))) {
                            i2 += 3;
                            if (bArr[i7] > -65) {
                            }
                        }
                        iA = -1;
                        break;
                    }
                    iA = sr50.a(bArr, i3, i);
                    break;
                }
                if (i3 >= i) {
                    break;
                }
                if (iA >= -62) {
                    i2 += 2;
                    if (bArr[i3] > -65) {
                    }
                }
                iA = -1;
                break;
            }
            i2 = i3;
        }
        return iA == 0;
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        switch (this.b) {
            case 20:
                ((v3o) obj).g();
                break;
            case 21:
                ((q250) obj).e();
                break;
            case 22:
                ((c450) obj).a();
                break;
            default:
                ((z850) obj).getClass();
                break;
        }
    }

    @Override // defpackage.b260
    public Object b() {
        switch (this.b) {
            case 14:
                pz60.c.get();
                Boolean bool = (Boolean) rz60.j.a();
                bool.getClass();
                return bool;
            case 15:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            default:
                uz60.c.get();
                Boolean bool2 = (Boolean) xz60.b.a();
                bool2.getClass();
                return bool2;
            case 16:
                dx60.c.get();
                Boolean bool3 = (Boolean) gx60.b.a();
                bool3.getClass();
                return bool3;
            case 17:
                ry60.c.get();
                Boolean bool4 = (Boolean) ty60.b.a();
                bool4.getClass();
                return bool4;
            case 18:
                aw60.c.get();
                Boolean bool5 = (Boolean) ew60.a.a();
                bool5.getClass();
                return bool5;
            case 19:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.p.a()).longValue());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                cw60.c.get();
                Long l = (Long) fw60.e.a();
                l.getClass();
                return l;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                cw60.c.get();
                Long l2 = (Long) fw60.M.a();
                l2.getClass();
                return l2;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                cw60.c.get();
                return (String) fw60.J.a();
        }
    }

    @Override // defpackage.iox
    public int c(a aVar) {
        return 1;
    }

    @Override // defpackage.jx30
    public kx30 d(r670 r670Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // defpackage.jx30
    public boolean e(r670 r670Var) {
        return false;
    }

    @Override // defpackage.ui30
    public mj30 f(ReplayRequest replayRequest) {
        return new ne20(replayRequest);
    }

    @Override // defpackage.jx30
    public int g(r670 r670Var) {
        return 1;
    }

    @Override // defpackage.iox
    public kox h(a aVar) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // defpackage.iox
    public boolean i(a aVar) {
        return false;
    }

    @Override // defpackage.wk6
    public /* synthetic */ Object l(Task task) {
        return null;
    }

    @Override // defpackage.e710
    public d710 r(ue3 ue3Var, Object obj) {
        pd00 pd00Var = (pd00) obj;
        ue3Var.getClass();
        pd00Var.getClass();
        return ue3Var.b(pd00Var.getUser().getRemoteId()) ? b710.a : c710.a;
    }

    public /* synthetic */ kmu(byte b) {
        this.b = b;
    }

    @Override // defpackage.zr30, defpackage.b260
    public Constructor b() throws IllegalAccessException, InvocationTargetException {
        int[] iArr = as30.d;
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(cs30.class).getConstructor(Integer.TYPE);
        }
        return null;
    }
}
