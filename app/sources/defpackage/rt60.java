package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.location.Location;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PersistableBundle;
import android.text.Editable;
import android.text.Selection;
import android.util.Base64;
import android.util.Log;
import android.view.KeyEvent;
import androidx.fragment.app.Fragment;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.util.network.NetworkDisconnectedException;
import com.facebook.Profile;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.tasks.Task;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.zip.Adler32;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rt60 implements AppSetIdClient, v0s, yy0, xy0 {
    public static rt60 e;
    public static rt60 i;
    public static volatile rt60 l;
    public Object b;
    public Object c;
    public Object d;
    public static final sp6 f = new sp6((byte) 0);
    public static final tp6 g = new tp6(0);
    public static final c56 h = new c56(6);
    public static final Object j = new Object();
    public static final ug5 k = new ug5();

    public rt60(byte b) {
        switch (b) {
            case 8:
                this.b = new onj(16);
                long[] jArr = juu.a;
                this.c = new nhl();
                this.d = new s7x();
                break;
            case 18:
                this.b = new un8((byte) 3);
                this.c = new un8((byte) 3);
                this.d = new un8((byte) 3);
                break;
            case 20:
                this.b = new Object();
                this.d = new ArrayBlockingQueue(512);
                break;
            default:
                this.d = new s7x();
                break;
        }
    }

    public static final SharedPreferences P(Context context) {
        return context.getSharedPreferences("app_set_id_storage", 0);
    }

    public static final void Q(Context context) throws vr60 {
        if (P(context).edit().putLong("app_set_id_last_used_time", System.currentTimeMillis()).commit()) {
            return;
        }
        String strValueOf = String.valueOf(context.getPackageName());
        Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID last used time for App ".concat(strValueOf) : new String("Failed to store app set ID last used time for App "));
        throw new vr60("Failed to store the app set ID last used time.");
    }

    public static boolean i(Editable editable, KeyEvent keyEvent, boolean z) {
        i510[] i510VarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (i510VarArr = (i510[]) editable.getSpans(selectionStart, selectionEnd, i510.class)) != null && i510VarArr.length > 0) {
                for (i510 i510Var : i510VarArr) {
                    int spanStart = editable.getSpanStart(i510Var);
                    int spanEnd = editable.getSpanEnd(i510Var);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean p(y8a y8aVar, Editable editable, int i2, int i3, boolean z) {
        int iMax;
        int iMin;
        if (editable != null && i2 >= 0 && i3 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    iMax = cm60.z(editable, selectionStart, Math.max(i2, 0));
                    iMin = cm60.A(editable, selectionEnd, Math.max(i3, 0));
                    if (iMax != -1 && iMin != -1) {
                    }
                } else {
                    iMax = Math.max(selectionStart - i2, 0);
                    iMin = Math.min(selectionEnd + i3, editable.length());
                }
                i510[] i510VarArr = (i510[]) editable.getSpans(iMax, iMin, i510.class);
                if (i510VarArr != null && i510VarArr.length > 0) {
                    for (i510 i510Var : i510VarArr) {
                        int spanStart = editable.getSpanStart(i510Var);
                        int spanEnd = editable.getSpanEnd(i510Var);
                        iMax = Math.min(spanStart, iMax);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax2 = Math.max(iMax, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    y8aVar.beginBatchEdit();
                    editable.delete(iMax2, iMin2);
                    y8aVar.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static void w(lxc lxcVar, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            lxcVar.n(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object A(long j2, yk6 yk6Var) {
        c4j c4jVar;
        if (yk6Var instanceof c4j) {
            c4jVar = (c4j) yk6Var;
            int i2 = c4jVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                c4jVar.j = i2 - Level.ALL_INT;
            } else {
                c4jVar = new c4j(this, yk6Var);
            }
        } else {
            c4jVar = new c4j(this, yk6Var);
        }
        Object obj = c4jVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = c4jVar.j;
        if (i3 == 0) {
            hzg.W(obj);
            io6 io6Var = (io6) this.c;
            b4j b4jVar = new b4j(this, null, this, j2, (byte) 1);
            c4jVar.j = 1;
            if (ln1.K0(io6Var, b4jVar, c4jVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object B(Set set, yk6 yk6Var) {
        e4j e4jVar;
        if (yk6Var instanceof e4j) {
            e4jVar = (e4j) yk6Var;
            int i2 = e4jVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                e4jVar.j = i2 - Level.ALL_INT;
            } else {
                e4jVar = new e4j(this, yk6Var);
            }
        } else {
            e4jVar = new e4j(this, yk6Var);
        }
        Object obj = e4jVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = e4jVar.j;
        if (i3 == 0) {
            hzg.W(obj);
            io6 io6Var = (io6) this.c;
            d4j d4jVar = new d4j(this, null, this, set);
            e4jVar.j = 1;
            if (ln1.K0(io6Var, d4jVar, e4jVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object C(yk6 yk6Var) {
        l1h l1hVar;
        Object objA;
        if (yk6Var instanceof l1h) {
            l1hVar = (l1h) yk6Var;
            int i2 = l1hVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                l1hVar.j = i2 - Level.ALL_INT;
            } else {
                l1hVar = new l1h(this, yk6Var);
            }
        } else {
            l1hVar = new l1h(this, yk6Var);
        }
        Object obj = l1hVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = l1hVar.j;
        Continuation continuation = null;
        if (i3 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.c;
            hp2 hp2Var = new hp2((Object) this, continuation, (byte) 8);
            nm9 nm9Var = new nm9((byte) 16);
            l1hVar.j = 1;
            objA = yzaVar.a(hp2Var, nm9Var, l1hVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new j1h((g1h) objA);
        }
        if (!(thB instanceof NetworkDisconnectedException)) {
            tfj.h(((ofy) this.d).a(), "IpLocationRepository", "Problem getting ipLocation", thB, null, null, 24);
        }
        return new i1h(thB);
    }

    public void D(qv2 qv2Var, int i2, boolean z) {
        tu2 tu2Var = (tu2) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(qv2Var.a.getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(q5r.a(qv2Var.c)).array());
        byte[] bArr = qv2Var.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i3 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i3 < i2) {
                        break;
                    }
                    ut3.j0("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", qv2Var);
                    return;
                }
            }
        }
        SQLiteDatabase sQLiteDatabaseA = ((tfu) this.c).a();
        String str = qv2Var.a;
        n5r n5rVar = qv2Var.c;
        Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(q5r.a(n5rVar))});
        try {
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(tu2Var.a(n5rVar, jLongValue, i2));
            Set set = ((uu2) tu2Var.b.get(n5rVar)).c;
            if (set.contains(svu.NETWORK_UNMETERED)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(svu.DEVICE_CHARGING)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(svu.DEVICE_IDLE)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i2);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", q5r.a(n5rVar));
            byte[] bArr2 = qv2Var.b;
            if (bArr2 != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr2, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {qv2Var, Integer.valueOf(value), Long.valueOf(tu2Var.a(n5rVar, jLongValue, i2)), lValueOf, Integer.valueOf(i2)};
            if (Log.isLoggable("TRuntime.JobInfoScheduler", 3)) {
                Log.d("TRuntime.JobInfoScheduler", String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object E(arb arbVar, q3y q3yVar, yk6 yk6Var) {
        iqb iqbVar;
        rt60 rt60Var;
        Object objA;
        q3y q3yVar2;
        if (yk6Var instanceof iqb) {
            iqbVar = (iqb) yk6Var;
            int i2 = iqbVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                iqbVar.k = i2 - Level.ALL_INT;
            } else {
                iqbVar = new iqb(this, yk6Var);
            }
        } else {
            iqbVar = new iqb(this, yk6Var);
        }
        Object obj = iqbVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = iqbVar.k;
        if (i3 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.c;
            Continuation continuation = null;
            rt60Var = this;
            x11 x11Var = new x11(q3yVar, rt60Var, arbVar, continuation, (byte) 5);
            qs qsVar = new qs((Object) q3yVar, (Object) rt60Var, continuation, (byte) 21);
            iqbVar.h = q3yVar;
            iqbVar.k = 1;
            objA = yzaVar.a(x11Var, qsVar, iqbVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            q3yVar2 = q3yVar;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            q3yVar2 = iqbVar.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
            rt60Var = this;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new eqb((osb) objA);
        }
        boolean z = thB instanceof NetworkDisconnectedException;
        if (!z) {
            if (q3yVar2 != null) {
                rt60 rt60Var2 = (rt60) q3yVar2.e;
                ((duy) ((g4y) q3yVar2.b)).getClass();
                rt60Var2.c = Long.valueOf(System.currentTimeMillis());
            }
            tfj.h(((ofy) rt60Var.d).a(), "ExploreSearchRepository", "Problem getting trails", thB, null, null, 24);
            if (q3yVar2 != null) {
                rt60 rt60Var3 = (rt60) q3yVar2.e;
                ((duy) ((g4y) q3yVar2.b)).getClass();
                rt60Var3.d = Long.valueOf(System.currentTimeMillis());
            }
        }
        return z ? dqb.a : new cqb(thB);
    }

    public void F(String str) {
        if (str != null) {
            this.b = str;
        } else {
            k530.j("Null backendName");
        }
    }

    public void G(k74 k74Var) {
        ((m74) this.d).b.c = k74Var;
    }

    public void H(Profile profile, boolean z) {
        boolean zEquals;
        Profile profile2 = (Profile) this.d;
        this.d = profile;
        if (z) {
            SharedPreferences sharedPreferences = ((z6) this.c).a;
            if (profile != null) {
                JSONObject jSONObjectA = profile.a();
                if (jSONObjectA != null) {
                    sharedPreferences.edit().putString("com.facebook.ProfileManager.CachedProfile", jSONObjectA.toString()).apply();
                }
            } else {
                sharedPreferences.edit().remove("com.facebook.ProfileManager.CachedProfile").apply();
            }
        }
        if (profile2 == null) {
            zEquals = profile == null;
        } else {
            zEquals = profile2.equals(profile);
        }
        if (zEquals) {
            return;
        }
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", profile2);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", profile);
        ((g7) this.b).s(intent);
    }

    public void I(j39 j39Var) {
        ((m74) this.d).b.a = j39Var;
    }

    public void J(huh huhVar) {
        ((m74) this.d).b.b = huhVar;
    }

    public void K(long j2) {
        ((m74) this.d).b.d = j2;
    }

    public void L(x86 x86Var, int i2, int i3, int i4) {
        int i5 = x86Var.d0;
        int i6 = x86Var.e0;
        x86Var.d0 = 0;
        x86Var.e0 = 0;
        x86Var.T(i3);
        x86Var.O(i4);
        if (i5 < 0) {
            x86Var.d0 = 0;
        } else {
            x86Var.d0 = i5;
        }
        if (i6 < 0) {
            x86Var.e0 = 0;
        } else {
            x86Var.e0 = i6;
        }
        x86 x86Var2 = (x86) this.d;
        x86Var2.x0 = i2;
        x86Var2.a0();
    }

    public od10 M(ens ensVar, z6h z6hVar, boolean z) {
        opv opvVar = (opv) this.b;
        b00 b00Var = (b00) opvVar.b;
        yns ynsVarC = ensVar.c();
        wns wnsVar = ynsVarC instanceof wns ? (wns) ynsVarC : null;
        l5r l5rVarC = wnsVar != null ? wnsVar.c() : null;
        hxh hxhVar = new hxh(opvVar, ensVar, true);
        if (l5rVarC == null) {
            vmh vmhVarN = N(ynsVarC, oie.I(q410.COMMON, z6hVar.f(), null, 6));
            if (z6hVar.f()) {
                return ((aal) b00Var.h).f.i(z ? sc20.OUT_VARIANCE : sc20.INVARIANT, vmhVarN, hxhVar);
            }
            return isg.A(((aal) b00Var.h).f.i(sc20.INVARIANT, vmhVarN, hxhVar), ((aal) b00Var.h).f.i(sc20.OUT_VARIANCE, vmhVarN, hxhVar).h0(true));
        }
        vcw vcwVarR = ((aal) b00Var.h).f.r(l5rVarC);
        vmh vmhVarT = z7j.T(vcwVarR, new bh1(new zg1[]{vcwVarR.getAnnotations(), hxhVar}));
        vmhVarT.getClass();
        vcw vcwVar = (vcw) vmhVarT;
        return z6hVar.f() ? vcwVar : isg.A(vcwVar, vcwVar.h0(true));
    }

    public vmh N(yns ynsVar, z6h z6hVar) {
        vmh vmhVarN;
        b00 b00Var = (b00) ((opv) this.b).b;
        if (ynsVar instanceof wns) {
            l5r l5rVarC = ((wns) ynsVar).c();
            return l5rVarC != null ? ((aal) b00Var.h).f.t(l5rVarC) : ((aal) b00Var.h).f.x();
        }
        boolean z = false;
        if (!(ynsVar instanceof nns)) {
            if (ynsVar instanceof ens) {
                return M((ens) ynsVar, z6hVar, false);
            }
            if (ynsVar instanceof bos) {
                yns ynsVarC = ((bos) ynsVar).c();
                return (ynsVarC == null || (vmhVarN = N(ynsVarC, z6hVar)) == null) ? ((aal) b00Var.h).f.n() : vmhVarN;
            }
            if (ynsVar == null) {
                return ((aal) b00Var.h).f.n();
            }
            qfu.k(ynsVar, "Unsupported type: ");
            return null;
        }
        nns nnsVar = (nns) ynsVar;
        if (!z6hVar.f() && z6hVar.d() != q410.SUPERTYPE) {
            z = true;
        }
        boolean zG = nnsVar.g();
        if (!zG && !z) {
            vcw vcwVarF = f(nnsVar, z6hVar, null);
            return vcwVarF != null ? vcwVarF : oua.c(mua.UNRESOLVED_JAVA_CLASS, nnsVar.e());
        }
        vcw vcwVarF2 = f(nnsVar, z6hVar.i(a7h.FLEXIBLE_LOWER_BOUND), null);
        if (vcwVarF2 == null) {
            return oua.c(mua.UNRESOLVED_JAVA_CLASS, nnsVar.e());
        }
        vcw vcwVarF3 = f(nnsVar, z6hVar.i(a7h.FLEXIBLE_UPPER_BOUND), vcwVarF2);
        if (vcwVarF3 == null) {
            return oua.c(mua.UNRESOLVED_JAVA_CLASS, nnsVar.e());
        }
        return zG ? new rzr(vcwVarF2, vcwVarF3) : isg.A(vcwVarF2, vcwVarF3);
    }

    public void O(x86 x86Var) {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        int size = x86Var.u0.size();
        for (int i2 = 0; i2 < size; i2++) {
            w86 w86Var = (w86) x86Var.u0.get(i2);
            v86[] v86VarArr = w86Var.U;
            v86 v86Var = v86VarArr[0];
            v86 v86Var2 = v86.MATCH_CONSTRAINT;
            if (v86Var == v86Var2 || v86VarArr[1] == v86Var2) {
                arrayList.add(w86Var);
            }
        }
        x86Var.w0.b = true;
    }

    public void a(bvh bvhVar, szg szgVar) {
        un8 un8Var = (un8) this.b;
        un8 un8Var2 = (un8) this.c;
        un8 un8Var3 = (un8) this.d;
        int i2 = d49.a[szgVar.ordinal()];
        if (i2 == 1) {
            un8Var.b(bvhVar);
            un8Var3.b(bvhVar);
            return;
        }
        if (i2 == 2) {
            un8Var2.b(bvhVar);
            un8Var3.b(bvhVar);
            return;
        }
        if (i2 == 3) {
            if (bvhVar.i != null) {
                un8Var3.b(bvhVar);
                return;
            } else {
                un8Var.b(bvhVar);
                return;
            }
        }
        if (i2 != 4) {
            k530.a();
        } else if (bvhVar.i != null) {
            un8Var3.b(bvhVar);
        } else {
            un8Var2.b(bvhVar);
        }
    }

    public qv2 b() {
        String strConcat = ((String) this.b) == null ? " backendName" : "";
        if (((n5r) this.d) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new qv2((String) this.b, (byte[]) this.c, (n5r) this.d);
        }
        k530.f("Missing required properties:".concat(strConcat));
        return null;
    }

    public String c() {
        Long l2 = (Long) this.c;
        Long l3 = (Long) this.d;
        if (l2 == null || l3 == null) {
            return null;
        }
        return ((String) this.b) + ServerSentEventKt.COLON + (l3.longValue() - l2.longValue());
    }

    @Override // defpackage.yy0
    public void d(Bundle bundle, String str) {
        CountDownLatch countDownLatch = (CountDownLatch) this.d;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object e(y3b y3bVar, yk6 yk6Var) {
        sle sleVar;
        ofy ofyVar = (ofy) this.b;
        if (yk6Var instanceof sle) {
            sleVar = (sle) yk6Var;
            int i2 = sleVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                sleVar.k = i2 - Level.ALL_INT;
            } else {
                sleVar = new sle(this, yk6Var);
            }
        } else {
            sleVar = new sle(this, yk6Var);
        }
        Object objK0 = sleVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = sleVar.k;
        Continuation continuation = null;
        if (i3 == 0) {
            hzg.W(objK0);
            tfj.i(ofyVar.a(), "AmplitudeExperimentConfigUseCase", "Checking for configuration defaults file", null, 12);
            rt60 rt60Var = (rt60) this.c;
            sleVar.h = y3bVar;
            sleVar.k = 1;
            objK0 = ln1.K0((io6) rt60Var.d, new ya0((Object) rt60Var, continuation, (byte) 0), sleVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            y3bVar = sleVar.h;
            hzg.W(objK0);
        }
        String str = (String) objK0;
        if (str.length() > 0) {
            tfj.i(ofyVar.a(), "AmplitudeExperimentConfigUseCase", d6e.h(str.length(), "Read string of size ", " from file"), null, 12);
            tfj.i(ofyVar.a(), "AmplitudeExperimentConfigUseCase", "Setting initial flags configuration on SDK", null, 12);
            tfj.c(ofyVar.a(), "AmplitudeExperimentConfigUseCase", str, null, 12);
            y3bVar.a = str;
        } else {
            tfj.i(ofyVar.a(), "AmplitudeExperimentConfigUseCase", "No configuration defaults file found", null, 12);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0124  */
    /* JADX WARN: Code duplicated, block: B:98:0x01cf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.List] */
    public vcw f(nns nnsVar, z6h z6hVar, vcw vcwVar) {
        nns nnsVar2;
        t210 t210VarY;
        y210 y210VarF;
        ?? M0;
        boolean z;
        Object d410Var;
        c410 c410VarB;
        x9l x9lVarJ;
        sc20 sc20VarS;
        opv opvVar = (opv) this.b;
        b00 b00Var = (b00) opvVar.b;
        boolean z2 = false;
        if (vcwVar == null || (t210VarY = vcwVar.a0()) == null) {
            nnsVar2 = nnsVar;
            t210VarY = q2j.Y(new hxh(opvVar, nnsVar2, false));
        } else {
            nnsVar2 = nnsVar;
        }
        t210 t210Var = t210VarY;
        h5h h5hVarC = nnsVar2.c();
        boolean z3 = true;
        fyh fyhVar = null;
        if (h5hVarC instanceof f5h) {
            f5h f5hVar = (f5h) h5hVarC;
            evd evdVarD = ((kns) f5hVar).d();
            if (evdVarD == null) {
                throw new AssertionError("Class type should have a FQ name: " + h5hVarC);
            }
            if (z6hVar.f() && evdVarD.equals(f7h.a)) {
                aps apsVar = (aps) b00Var.i;
                dgh dghVar = aps.d[0];
                dghVar.getClass();
                ckl cklVarE = ckl.e(c5q.t(dghVar.getName()));
                do4 do4VarC = ((kuk) apsVar.b.getValue()).c(cklVarE, y3n.FROM_REFLECTION);
                x9lVarJ = do4VarC instanceof x9l ? (x9l) do4VarC : null;
                if (x9lVarJ == null) {
                    x9lVarJ = apsVar.a.B(new jn4(k2x.i, cklVarE), a.c(1));
                }
            } else {
                zkh zkhVar = ((aal) b00Var.h).f;
                zkhVar.getClass();
                jn4 jn4VarF = v6h.f(evdVarD);
                x9lVarJ = jn4VarF != null ? zkhVar.j(jn4VarF.a()) : null;
                if (x9lVarJ == null) {
                    x9lVarJ = null;
                } else {
                    fvd fvdVarF = w69.f(x9lVarJ);
                    HashMap map = v6h.k;
                    if (map.containsKey(fvdVarF)) {
                        if (z6hVar.c() == a7h.FLEXIBLE_LOWER_BOUND || z6hVar.d() == q410.SUPERTYPE) {
                            x9lVarJ = ofj.w(x9lVarJ);
                        } else if (b0f.B((yns) CollectionsKt.f0(nnsVar2.f()))) {
                            fvd fvdVarF2 = w69.f(x9lVarJ);
                            String str = v6h.a;
                            evd evdVar = (evd) map.get(fvdVarF2);
                            if (evdVar == null) {
                                i1f.w("Given class ", x9lVarJ, " is not a read-only collection");
                                return null;
                            }
                            x9l x9lVarJ2 = y69.i(x9lVarJ).d().j(evdVar);
                            x9lVarJ2.getClass();
                            List parameters = x9lVarJ2.f().getParameters();
                            parameters.getClass();
                            t310 t310Var = (t310) CollectionsKt.f0(parameters);
                            if (t310Var != null && (sc20VarS = t310Var.s()) != null && sc20VarS != sc20.OUT_VARIANCE) {
                                x9lVarJ = ofj.w(x9lVarJ);
                            }
                        }
                    }
                }
            }
            if (x9lVarJ == null) {
                un8 un8Var = (un8) ((c6j) b00Var.f).c;
                if (un8Var == null) {
                    Intrinsics.l("resolver");
                    throw null;
                }
                x9lVarJ = un8Var.N(f5hVar);
            }
            if (x9lVarJ == null || (y210VarF = x9lVarJ.f()) == null) {
                nnsVar2.d();
                throw null;
            }
        } else {
            if (!(h5hVarC instanceof zns)) {
                qfu.h(h5hVarC, "Unknown classifier kind: ");
                return null;
            }
            t310 t310VarO = ((z310) this.c).o((zns) h5hVarC);
            y210VarF = t310VarO != null ? t310VarO.f() : null;
        }
        if (y210VarF == null) {
            return null;
        }
        boolean z4 = (z6hVar.c() == a7h.FLEXIBLE_LOWER_BOUND || z6hVar.f() || z6hVar.d() == q410.SUPERTYPE) ? false : true;
        if (Intrinsics.f(vcwVar != null ? vcwVar.c0() : null, y210VarF) && !nnsVar2.g() && z4) {
            return vcwVar.h0(true);
        }
        if (!nnsVar2.g()) {
            if (nnsVar2.f().isEmpty()) {
                List parameters2 = y210VarF.getParameters();
                parameters2.getClass();
                if (parameters2.isEmpty()) {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
        }
        List parameters3 = y210VarF.getParameters();
        parameters3.getClass();
        if (z3) {
            List<t310> list = parameters3;
            M0 = new ArrayList(jz4.q(10, list));
            for (t310 t310Var2 : list) {
                if (z7j.N(t310Var2, null, z6hVar.e())) {
                    c410VarB = t410.l(t310Var2, z6hVar);
                } else {
                    y210 y210Var = y210VarF;
                    y210VarF = y210Var;
                    c410VarB = pk5.B(t310Var2, z6hVar.h(nnsVar.g()), (s39) this.d, new j2i((fcj) b00Var.a, new e7h(this, t310Var2, z6hVar, y210Var, nnsVar2)));
                }
                M0.add(c410VarB);
                nnsVar2 = nnsVar;
            }
        } else if (parameters3.size() != nnsVar.f().size()) {
            List<t310> list2 = parameters3;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            for (t310 t310Var3 : list2) {
                mua muaVar = mua.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER;
                String strB = t310Var3.getName().b();
                strB.getClass();
                arrayList.add(new d410(oua.c(muaVar, strB)));
            }
            M0 = CollectionsKt.M0(arrayList);
        } else {
            u52 u52VarT0 = CollectionsKt.T0(nnsVar.f());
            ArrayList arrayList2 = new ArrayList(jz4.q(10, u52VarT0));
            Iterator it = u52VarT0.iterator();
            while (true) {
                s3 s3Var = (s3) it;
                if (!((Iterator) s3Var.d).hasNext()) {
                    break;
                }
                IndexedValue indexedValue = (IndexedValue) s3Var.next();
                int i2 = indexedValue.a;
                yns ynsVar = (yns) indexedValue.b;
                parameters3.size();
                t310 t310Var4 = (t310) parameters3.get(i2);
                q410 q410Var = q410.COMMON;
                z6h z6hVarI = oie.I(q410Var, z2, fyhVar, 7);
                t310Var4.getClass();
                if (ynsVar instanceof bos) {
                    bos bosVar = (bos) ynsVar;
                    yns ynsVarC = bosVar.c();
                    sc20 sc20Var = bosVar.d() ? sc20.OUT_VARIANCE : sc20.IN_VARIANCE;
                    if (ynsVarC == null || !(t310Var4.s() == sc20.INVARIANT || sc20Var == t310Var4.s())) {
                        z = false;
                        d410Var = t410.l(t310Var4, z6hVarI);
                    } else {
                        hg1 hg1VarK = qri.K(opvVar, bosVar);
                        z = false;
                        vmh vmhVarN = N(ynsVarC, oie.I(q410Var, false, null, 7));
                        if (hg1VarK != null) {
                            ArrayList arrayListR0 = CollectionsKt.r0(hg1VarK, vmhVarN.getAnnotations());
                            vmhVarN = z7j.T(vmhVarN, arrayListR0.isEmpty() ? ofj.d : new bh1(arrayListR0, (byte) 0));
                        }
                        d410Var = z7j.B(vmhVarN, sc20Var, t310Var4);
                    }
                } else {
                    z = z2;
                    d410Var = new d410(N(ynsVar, z6hVarI), sc20.INVARIANT);
                }
                arrayList2.add(d410Var);
                z2 = z;
                fyhVar = null;
            }
            M0 = CollectionsKt.M0(arrayList2);
        }
        return isg.Z(t210Var, y210VarF, M0, z4);
    }

    @Override // defpackage.xy0
    public void g(Bundle bundle) {
        synchronized (this.c) {
            try {
                hct hctVar = hct.l;
                hctVar.C("Logging event _ae to Firebase Analytics with params " + bundle);
                this.d = new CountDownLatch(1);
                ((s0f) this.b).g(bundle);
                hctVar.C("Awaiting app exception callback from Analytics...");
                try {
                    if (((CountDownLatch) this.d).await(500L, TimeUnit.MILLISECONDS)) {
                        hctVar.C("App exception callback received from Analytics listener.");
                    } else {
                        hctVar.D("Timeout exceeded while awaiting app exception callback from Analytics listener.", null);
                    }
                } catch (InterruptedException unused) {
                    Log.e("FirebaseCrashlytics", "Interrupted while awaiting app exception callback from Analytics listener.", null);
                }
                this.d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.appset.AppSetIdClient
    public Task getAppSetIdInfo() {
        hey heyVar = new hey();
        ((ExecutorService) this.d).execute(new l650(this, heyVar, (byte) 11));
        return heyVar.a;
    }

    @Override // defpackage.p0s
    public Object getValue(Object obj, dgh dghVar) {
        ((Fragment) obj).getClass();
        dghVar.getClass();
        return this.d;
    }

    public boolean h(bvh bvhVar) {
        return !(bvhVar.i == null) && (((qsw) ((un8) this.b).c).contains(bvhVar) || ((qsw) ((un8) this.c).c).contains(bvhVar));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object j(arb arbVar, yk6 yk6Var) {
        gqb gqbVar;
        Object objA;
        if (yk6Var instanceof gqb) {
            gqbVar = (gqb) yk6Var;
            int i2 = gqbVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                gqbVar.j = i2 - Level.ALL_INT;
            } else {
                gqbVar = new gqb(this, yk6Var);
            }
        } else {
            gqbVar = new gqb(this, yk6Var);
        }
        Object obj = gqbVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = gqbVar.j;
        Continuation continuation = null;
        if (i3 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.c;
            g60 g60Var = new g60(arbVar, this, continuation, (byte) 17);
            hqb hqbVar = new hqb(arbVar, null);
            gqbVar.j = 1;
            objA = yzaVar.a(g60Var, hqbVar, gqbVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new aqb(((Number) objA).intValue());
        }
        boolean z = thB instanceof NetworkDisconnectedException;
        if (!z) {
            tfj.h(((ofy) this.d).a(), "ExploreSearchRepository", "Problem getting trail count", thB, null, null, 24);
        }
        return z ? zpb.a : new ypb(thB);
    }

    public k74 k() {
        return ((m74) this.d).b.c;
    }

    public w7j l() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((s7x) this.d)) {
            try {
                w7j w7jVar = (w7j) this.c;
                if (w7jVar != null && localeList == ((LocaleList) this.b)) {
                    return w7jVar;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList.add(new u7j(localeList.get(i2)));
                }
                w7j w7jVar2 = new w7j(arrayList);
                this.b = localeList;
                this.c = w7jVar2;
                return w7jVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public j39 m() {
        return ((m74) this.d).b.a;
    }

    public huh n() {
        return ((m74) this.d).b.b;
    }

    public long o() {
        return ((m74) this.d).b.d;
    }

    public boolean q(CharSequence charSequence, int i2, int i3, h510 h510Var) {
        if ((h510Var.c & 3) == 0) {
            en8 en8Var = (en8) this.d;
            u2l u2lVarB = h510Var.b();
            int iA = u2lVarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) u2lVarB.e).getShort(iA + u2lVarB.b);
            }
            en8Var.getClass();
            ThreadLocal threadLocal = en8.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i2 < i3) {
                sb.append(charSequence.charAt(i2));
                i2++;
            }
            boolean zQ = fti.Q(en8Var.a, sb.toString());
            int i4 = h510Var.c & 4;
            h510Var.c = zQ ? i4 | 2 : i4 | 1;
        }
        return (h510Var.c & 3) == 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object r(boolean z, yk6 yk6Var) {
        tle tleVar;
        y3b y3bVar;
        y3b y3bVar2;
        if (yk6Var instanceof tle) {
            tleVar = (tle) yk6Var;
            int i2 = tleVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                tleVar.k = i2 - Level.ALL_INT;
            } else {
                tleVar = new tle(this, yk6Var);
            }
        } else {
            tleVar = new tle(this, yk6Var);
        }
        Object obj = tleVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i3 = tleVar.k;
        if (i3 == 0) {
            hzg.W(obj);
            y3bVar = (y3b) this.d;
            y3bVar.c = false;
            y3bVar.e = true;
            if (z) {
                tleVar.h = y3bVar;
                tleVar.k = 1;
                if (e(y3bVar, tleVar) == obj2) {
                    return obj2;
                }
                y3bVar2 = y3bVar;
            }
            return y3bVar.a();
        }
        if (i3 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        y3bVar2 = tleVar.h;
        hzg.W(obj);
        y3bVar = y3bVar2;
        return y3bVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0107  */
    /* JADX WARN: Code duplicated, block: B:34:0x010a  */
    /* JADX WARN: Code duplicated, block: B:36:0x010e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0147  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r12v4, types: [android.location.Location, java.lang.Object, java.lang.String, java.util.Set] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r5v0 */
    public Object s(double d, Location location, yk6 yk6Var) {
        tpe tpeVar;
        Location location2;
        String str;
        double d2;
        tpe tpeVar2;
        String str2;
        Location location3;
        double d3;
        String str3;
        o9b o9bVar;
        int iT;
        rje rjeVarA;
        jje jjeVar;
        double latitude;
        double longitude;
        rje rjeVar;
        ofy ofyVar = (ofy) this.d;
        if (yk6Var instanceof tpe) {
            tpeVar = (tpe) yk6Var;
            int i2 = tpeVar.n;
            if ((i2 & Level.ALL_INT) != 0) {
                tpeVar.n = i2 - Level.ALL_INT;
            } else {
                tpeVar = new tpe(this, yk6Var);
            }
        } else {
            tpeVar = new tpe(this, yk6Var);
        }
        tpe tpeVar3 = tpeVar;
        Object objB = tpeVar3.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = tpeVar3.n;
        ?? r5 = 0;
        int i4 = 1;
        if (i3 == 0) {
            hzg.W(objB);
            double latitude2 = location.getLatitude();
            double longitude2 = location.getLongitude();
            String strK = n3l.k(d);
            StringBuilder sbT = rr4.t("(", latitude2, ",");
            sbT.append(longitude2);
            sbT.append(") at ");
            sbT.append(strK);
            String string = sbT.toString();
            tfj.i(ofyVar.a(), "GetGeoIsochroneJsonUseCase", "Checking isochrone cache for ".concat(string), null, 12);
            jje jjeVar2 = (jje) this.c;
            double latitude3 = location.getLatitude();
            double longitude3 = location.getLongitude();
            location2 = location;
            tpeVar3.i = location2;
            tpeVar3.j = string;
            tpeVar3.h = d;
            tpeVar3.n = i4;
            Object objB2 = jjeVar2.b(latitude3, longitude3, d, tpeVar3);
            if (objB2 != vo6Var) {
                str = string;
                objB = objB2;
                d2 = d;
            }
            return vo6Var;
        }
        if (i3 == i4) {
            double d4 = tpeVar3.h;
            String str4 = tpeVar3.j;
            Location location4 = tpeVar3.i;
            hzg.W(objB);
            location2 = location4;
            str = str4;
            d2 = d4;
        } else {
            if (i3 == 2) {
                d3 = tpeVar3.h;
                str2 = tpeVar3.j;
                location3 = tpeVar3.i;
                hzg.W(objB);
                r5 = 0;
                tpeVar2 = tpeVar3;
                str3 = "GetGeoIsochroneJsonUseCase";
                i4 = i4;
                o9bVar = (o9b) objB;
                iT = phd.t(o9bVar);
                if (iT != 0) {
                    if (iT == i4) {
                        return qpe.a;
                    }
                    k530.a();
                    return r5;
                }
                rjeVarA = ((n9b) o9bVar).a();
                tfj.i(ofyVar.a(), str3, rr4.l("Adding to isochrone cache for ", str2), r5, 12);
                jjeVar = (jje) this.c;
                latitude = location3.getLatitude();
                longitude = location3.getLongitude();
                tpeVar2.i = r5;
                tpeVar2.j = r5;
                tpeVar2.k = rjeVarA;
                tpeVar2.h = d3;
                tpeVar2.n = 3;
                if (jjeVar.a(latitude, longitude, d3, rjeVarA, tpeVar2) != vo6Var) {
                    rjeVar = rjeVarA;
                }
                return vo6Var;
            }
            if (i3 != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rjeVar = tpeVar3.k;
            hzg.W(objB);
        }
        return new rpe(rjeVar, false);
        rje rjeVar2 = (rje) objB;
        if (rjeVar2 != null) {
            tfj.i(ofyVar.a(), "GetGeoIsochroneJsonUseCase", rr4.l("Isochrone cache hit for ", str), r5, 12);
            return new rpe(rjeVar2, i4);
        }
        opv opvVar = (opv) this.b;
        double latitude4 = location2.getLatitude();
        double longitude4 = location2.getLongitude();
        n3l n3lVar = new n3l(d2);
        tpeVar3.i = location2;
        tpeVar3.j = str;
        tpeVar3.k = r5;
        tpeVar3.h = d2;
        tpeVar3.n = 2;
        tpeVar2 = tpeVar3;
        String str5 = str;
        double d5 = d2;
        objB = opvVar.b(latitude4, longitude4, n3lVar, tpeVar2);
        if (objB != vo6Var) {
            str2 = str5;
            location3 = location2;
            d3 = d5;
            o9bVar = (o9b) objB;
            iT = phd.t(o9bVar);
            if (iT != 0) {
                if (iT == i4) {
                    return qpe.a;
                }
                k530.a();
                return r5;
            }
            rjeVarA = ((n9b) o9bVar).a();
            tfj.i(ofyVar.a(), str3, rr4.l("Adding to isochrone cache for ", str2), r5, 12);
            jjeVar = (jje) this.c;
            latitude = location3.getLatitude();
            longitude = location3.getLongitude();
            tpeVar2.i = r5;
            tpeVar2.j = r5;
            tpeVar2.k = rjeVarA;
            tpeVar2.h = d3;
            tpeVar2.n = 3;
            if (jjeVar.a(latitude, longitude, d3, rjeVarA, tpeVar2) != vo6Var) {
                rjeVar = rjeVarA;
                return new rpe(rjeVar, false);
            }
        }
        return vo6Var;
    }

    @Override // defpackage.v0s
    public void setValue(Object obj, dgh dghVar, Object obj2) {
        ((Fragment) obj).getClass();
        dghVar.getClass();
        this.d = obj2;
    }

    public boolean t() {
        return !(((qsw) ((un8) this.b).c).isEmpty() && ((qsw) ((un8) this.d).c).isEmpty() && ((qsw) ((un8) this.c).c).isEmpty());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Serializable u(yk6 yk6Var) {
        z3j z3jVar;
        if (yk6Var instanceof z3j) {
            z3jVar = (z3j) yk6Var;
            int i2 = z3jVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                z3jVar.j = i2 - Level.ALL_INT;
            } else {
                z3jVar = new z3j(this, yk6Var);
            }
        } else {
            z3jVar = new z3j(this, yk6Var);
        }
        Object objK0 = z3jVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = z3jVar.j;
        if (i3 == 0) {
            hzg.W(objK0);
            io6 io6Var = (io6) this.c;
            md9 md9Var = new md9(this, (Continuation) null, this);
            z3jVar.j = 1;
            objK0 = ln1.K0(io6Var, md9Var, z3jVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        HashSet hashSet = (HashSet) objK0;
        return hashSet != null ? hashSet : jaa.b;
    }

    public boolean v(int i2, e83 e83Var, w86 w86Var) {
        d83 d83Var = (d83) this.c;
        v86[] v86VarArr = w86Var.U;
        int[] iArr = w86Var.u;
        d83Var.a = v86VarArr[0];
        d83Var.b = v86VarArr[1];
        d83Var.c = w86Var.s();
        d83Var.d = w86Var.m();
        d83Var.i = false;
        d83Var.j = i2;
        v86 v86Var = d83Var.a;
        v86 v86Var2 = v86.MATCH_CONSTRAINT;
        boolean z = v86Var == v86Var2;
        boolean z2 = d83Var.b == v86Var2;
        boolean z3 = z && w86Var.Y > 0.0f;
        boolean z4 = z2 && w86Var.Y > 0.0f;
        if (z3 && iArr[0] == 4) {
            d83Var.a = v86.FIXED;
        }
        if (z4 && iArr[1] == 4) {
            d83Var.b = v86.FIXED;
        }
        e83Var.b(w86Var, d83Var);
        w86Var.T(d83Var.e);
        w86Var.O(d83Var.f);
        w86Var.F = d83Var.h;
        w86Var.K(d83Var.g);
        d83Var.j = 0;
        return d83Var.i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object x(long j2, yk6 yk6Var) {
        a4j a4jVar;
        if (yk6Var instanceof a4j) {
            a4jVar = (a4j) yk6Var;
            int i2 = a4jVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                a4jVar.j = i2 - Level.ALL_INT;
            } else {
                a4jVar = new a4j(this, yk6Var);
            }
        } else {
            a4jVar = new a4j(this, yk6Var);
        }
        Object obj = a4jVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = a4jVar.j;
        if (i3 == 0) {
            hzg.W(obj);
            io6 io6Var = (io6) this.c;
            b4j b4jVar = new b4j(this, null, this, j2, (byte) 0);
            a4jVar.j = 1;
            if (ln1.K0(io6Var, b4jVar, a4jVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    public Object y(CharSequence charSequence, int i2, int i3, int i4, boolean z, c9a c9aVar) {
        int i5;
        char c;
        e9a e9aVar = new e9a((y2l) ((opv) this.c).d);
        int iCodePointAt = Character.codePointAt(charSequence, i2);
        int i6 = 0;
        boolean zB = true;
        int iCharCount = i2;
        loop0: while (true) {
            i5 = iCharCount;
            while (true) {
                if (iCharCount < i3 && i6 < i4 && zB) {
                    y2l y2lVar = (y2l) e9aVar.c.a.get(iCodePointAt);
                    if (e9aVar.a == 2) {
                        if (y2lVar != null) {
                            e9aVar.c = y2lVar;
                            e9aVar.f++;
                        } else {
                            if (iCodePointAt == 65038) {
                                e9aVar.a();
                            } else if (iCodePointAt != 65039) {
                                y2l y2lVar2 = e9aVar.c;
                                if (y2lVar2.b != null) {
                                    if (e9aVar.f != 1) {
                                        e9aVar.d = y2lVar2;
                                        e9aVar.a();
                                    } else if (e9aVar.b()) {
                                        e9aVar.d = e9aVar.c;
                                        e9aVar.a();
                                    } else {
                                        e9aVar.a();
                                    }
                                    c = 3;
                                } else {
                                    e9aVar.a();
                                }
                            }
                            c = 1;
                        }
                        c = 2;
                    } else if (y2lVar == null) {
                        e9aVar.a();
                        c = 1;
                    } else {
                        e9aVar.a = (byte) 2;
                        e9aVar.c = y2lVar;
                        e9aVar.f = 1;
                        c = 2;
                    }
                    e9aVar.e = iCodePointAt;
                    if (c == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i5)) + i5;
                        if (iCharCount >= i3) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i3) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c == 3) {
                        if (!z && q(charSequence, i5, iCharCount, e9aVar.d.b)) {
                            break;
                        }
                        zB = c9aVar.b(charSequence, i5, iCharCount, e9aVar.d.b);
                        i6++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (e9aVar.a == 2 && e9aVar.c.b != null && ((e9aVar.f > 1 || e9aVar.b()) && i6 < i4 && zB && (z || !q(charSequence, i5, iCharCount, e9aVar.c.b)))) {
            c9aVar.b(charSequence, i5, iCharCount, e9aVar.c.b);
        }
        return c9aVar.a();
    }

    public void z(Bitmap bitmap, String str) {
        synchronized (j) {
            ((emj) ((Map) this.d).get(str)).f(bitmap);
        }
    }

    public /* synthetic */ rt60(Object obj, Object obj2, Object obj3) {
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public rt60(HashMap map, HashMap map2, HashMap map3, String str, String str2, String str3) {
        this.b = map;
        this.c = map2;
        this.d = map3;
    }

    public rt60(String str) {
        this.b = str;
    }

    public rt60(Fragment fragment, Function1 function1) {
        this.b = fragment;
        this.c = function1;
        fragment.getLifecycle().a(new yn2(this));
    }

    public rt60(x86 x86Var) {
        this.b = new ArrayList();
        this.c = new d83();
        this.d = x86Var;
    }
}
