package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.google.android.gms.ads.internal.client.zzr;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dx30 implements iz50 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dx30(r340 r340Var, Uri uri) {
        this.a = (byte) 0;
        this.b = uri;
    }

    @Override // defpackage.iz50
    public final Object apply(Object obj) {
        boolean z;
        String str;
        int i;
        int i2;
        String strO;
        float f;
        int i3;
        DisplayMetrics displayMetrics;
        byte b = this.a;
        byte b2 = 0;
        int i4 = -1;
        String str2 = null;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Uri uri = (Uri) obj2;
                String str3 = (String) obj;
                return !TextUtils.isEmpty(str3) ? r340.j4(uri, "nas", str3) : uri;
            case 1:
                f2w f2wVar = (f2w) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                qa40 qa40Var = xa40.a;
                qb40 qb40Var = qb40.d;
                ypu ypuVar = qb40Var.b;
                SharedPreferences sharedPreferencesD = ypu.d((Context) f2wVar.d);
                if (sharedPreferencesD != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferencesD.edit();
                    for (qa40 qa40Var2 : qb40Var.a.a) {
                        if (qa40Var2.a == 1) {
                            Object objA = qa40Var2.a(jSONObject);
                            switch (qa40Var2.e) {
                                case 0:
                                    editorEdit.putBoolean(qa40Var2.b, ((Boolean) objA).booleanValue());
                                    break;
                                case 1:
                                    editorEdit.putInt(qa40Var2.b, ((Integer) objA).intValue());
                                    break;
                                case 2:
                                    editorEdit.putLong(qa40Var2.b, ((Long) objA).longValue());
                                    break;
                                case 3:
                                    editorEdit.putFloat(qa40Var2.b, ((Float) objA).floatValue());
                                    break;
                                default:
                                    editorEdit.putString(qa40Var2.b, (String) objA);
                                    break;
                            }
                        }
                    }
                    if (jSONObject != null) {
                        editorEdit.putString("flag_configuration", jSONObject.toString());
                    } else {
                        zvz.T("Flag Json is null.");
                    }
                    ypu ypuVar2 = qb40.d.b;
                    editorEdit.commit();
                    SharedPreferences sharedPreferences = (SharedPreferences) f2wVar.e;
                    if (sharedPreferences != null) {
                        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                        g470.A.getClass();
                        editorEdit2.putLong("js_last_update", System.currentTimeMillis()).apply();
                    }
                }
                return null;
            case 2:
                t850 t850Var = (t850) obj2;
                gt40 gt40Var = (gt40) obj;
                gt40Var.c1("/result", t850Var.h);
                wt40 wt40VarW = gt40Var.W();
                v740 v740Var = new v740(t850Var.c, null);
                cf50 cf50Var = t850Var.i;
                it50 it50Var = t850Var.j;
                pa50 pa50Var = t850Var.d;
                o850 o850Var = t850Var.a;
                wt40VarW.l(null, o850Var, o850Var, o850Var, o850Var, false, null, v740Var, null, null, cf50Var, it50Var, pa50Var, null, null, null, null, null, null);
                return gt40Var;
            case 3:
                return ((ev40) obj2).h();
            case 4:
                ak50 ak50Var = (ak50) obj2;
                dq50 dq50Var = (dq50) ak50Var.b;
                zzr zzrVar = dq50Var.e;
                zzr[] zzrVarArr = zzrVar.h;
                if (zzrVarArr == null) {
                    String str4 = zzrVar.b;
                    z = zzrVar.j;
                    str = str4;
                } else {
                    z = false;
                    boolean z2 = false;
                    boolean z3 = false;
                    str = null;
                    for (zzr zzrVar2 : zzrVarArr) {
                        boolean z4 = zzrVar2.j;
                        if (!z4 && !z2) {
                            str = zzrVar2.b;
                            z2 = true;
                        }
                        if (z4) {
                            if (!z3) {
                                z = true;
                            }
                            z3 = true;
                        }
                        if (!z2 || !z3) {
                        }
                    }
                }
                Resources resources = ((Context) ak50Var.c).getResources();
                if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
                    i = 0;
                    i2 = 0;
                    strO = null;
                    f = 0.0f;
                } else {
                    lp40 lp40Var = (lp40) ak50Var.e;
                    float f2 = displayMetrics.density;
                    int i5 = displayMetrics.widthPixels;
                    int i6 = displayMetrics.heightPixels;
                    strO = lp40Var.d().o();
                    i2 = i6;
                    i = i5;
                    f = f2;
                }
                StringBuilder sb = new StringBuilder();
                zzr[] zzrVarArr2 = zzrVar.h;
                if (zzrVarArr2 != null) {
                    boolean z5 = false;
                    for (zzr zzrVar3 : zzrVarArr2) {
                        if (zzrVar3.j) {
                            z5 = true;
                        } else {
                            if (sb.length() != 0) {
                                sb.append("|");
                            }
                            int i7 = zzrVar3.f;
                            if (i7 == -1) {
                                i7 = f != 0.0f ? (int) (zzrVar3.g / f) : -1;
                            }
                            sb.append(i7);
                            sb.append("x");
                            int i8 = zzrVar3.c;
                            if (i8 == -2) {
                                i8 = f != 0.0f ? (int) (zzrVar3.d / f) : -2;
                            }
                            sb.append(i8);
                        }
                    }
                    if (z5) {
                        if (sb.length() != 0) {
                            i3 = 0;
                            sb.insert(0, "|");
                        } else {
                            i3 = 0;
                        }
                        sb.insert(i3, "320x50");
                    }
                }
                return new ik50(zzrVar, str, z, sb.toString(), f, i, i2, strO, dq50Var.q);
            case 5:
                ((rk50) obj2).a.h("AppSetIdInfoSignal", (Exception) obj);
                return new sk50(str2, i4, b2);
            case 6:
                ((lp40) ((hk50) obj2).b).h("AppSetIdInfoGmscoreSignal", (Exception) obj);
                return new sk50(str2, i4, (byte) 3);
            case 7:
                ((nn50) obj2).a.h("TrustlessTokenSignal", (Exception) obj);
                return new gk50(str2, (byte) 5);
            default:
                br50 br50Var = (br50) obj2;
                br50Var.c = (cz40) obj;
                return br50Var;
        }
    }

    public /* synthetic */ dx30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
