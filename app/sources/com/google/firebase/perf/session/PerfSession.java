package com.google.firebase.perf.session;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.perf.util.Timer;
import defpackage.cu5;
import defpackage.htv;
import defpackage.jy9;
import defpackage.ws5;
import defpackage.wup;
import defpackage.xup;
import defpackage.yao;
import defpackage.zt5;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class PerfSession implements Parcelable {
    public static final Parcelable.Creator<PerfSession> CREATOR = new a();
    public final String b;
    public final Timer c;
    public boolean d;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public class a implements Parcelable.Creator<PerfSession> {
        @Override // android.os.Parcelable.Creator
        public final PerfSession createFromParcel(Parcel parcel) {
            return new PerfSession(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final PerfSession[] newArray(int i) {
            return new PerfSession[i];
        }
    }

    public PerfSession(Parcel parcel) {
        this.d = false;
        this.b = parcel.readString();
        this.d = parcel.readByte() != 0;
        this.c = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
    }

    public static xup[] b(List list) {
        if (list.isEmpty()) {
            return null;
        }
        xup[] xupVarArr = new xup[list.size()];
        xup xupVarA = ((PerfSession) list.get(0)).a();
        boolean z = false;
        for (int i = 1; i < list.size(); i++) {
            xup xupVarA2 = ((PerfSession) list.get(i)).a();
            if (z || !((PerfSession) list.get(i)).d) {
                xupVarArr[i] = xupVarA2;
            } else {
                xupVarArr[0] = xupVarA2;
                xupVarArr[i] = xupVarA;
                z = true;
            }
        }
        if (!z) {
            xupVarArr[0] = xupVarA;
        }
        return xupVarArr;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x008e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0098  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ce  */
    public static PerfSession c(String str) {
        boolean z;
        cu5 cu5Var;
        yao yaoVar;
        yao yaoVarB;
        double dDoubleValue;
        PerfSession perfSession = new PerfSession(str.replace("-", ""), new jy9((byte) 29));
        ws5 ws5VarE = ws5.e();
        if (ws5VarE.o()) {
            double dRandom = Math.random();
            synchronized (cu5.class) {
                cu5Var = cu5.g;
                if (cu5Var == null) {
                    cu5Var = new cu5();
                    cu5.g = cu5Var;
                }
            }
            yao yaoVarI = ws5VarE.i(cu5Var);
            if (yaoVarI.b()) {
                dDoubleValue = ((Double) yaoVarI.a()).doubleValue() / 100.0d;
                if (!ws5.p(dDoubleValue)) {
                    yaoVar = ws5VarE.a.getDouble("fpr_vc_session_sampling_rate");
                    if (yaoVar.b() || !ws5.p(((Double) yaoVar.a()).doubleValue())) {
                        yaoVarB = ws5VarE.b(cu5Var);
                        if (!yaoVarB.b() && ws5.p(((Double) yaoVarB.a()).doubleValue())) {
                            dDoubleValue = ((Double) yaoVarB.a()).doubleValue();
                        } else if (ws5VarE.a.isLastFetchFailed()) {
                            dDoubleValue = 1.0E-5d;
                        } else {
                            dDoubleValue = 0.01d;
                        }
                    } else {
                        ws5VarE.c.d(((Double) yaoVar.a()).doubleValue(), "com.google.firebase.perf.SessionSamplingRate");
                        dDoubleValue = ((Double) yaoVar.a()).doubleValue();
                    }
                }
            } else {
                yaoVar = ws5VarE.a.getDouble("fpr_vc_session_sampling_rate");
                if (yaoVar.b()) {
                    yaoVarB = ws5VarE.b(cu5Var);
                    if (!yaoVarB.b()) {
                        if (ws5VarE.a.isLastFetchFailed()) {
                            dDoubleValue = 1.0E-5d;
                        } else {
                            dDoubleValue = 0.01d;
                        }
                    } else if (ws5VarE.a.isLastFetchFailed()) {
                        dDoubleValue = 1.0E-5d;
                    } else {
                        dDoubleValue = 0.01d;
                    }
                } else {
                    yaoVarB = ws5VarE.b(cu5Var);
                    if (!yaoVarB.b()) {
                        if (ws5VarE.a.isLastFetchFailed()) {
                            dDoubleValue = 1.0E-5d;
                        } else {
                            dDoubleValue = 0.01d;
                        }
                    } else if (ws5VarE.a.isLastFetchFailed()) {
                        dDoubleValue = 1.0E-5d;
                    } else {
                        dDoubleValue = 0.01d;
                    }
                }
            }
            if (dRandom < dDoubleValue) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        perfSession.d = z;
        return perfSession;
    }

    public final xup a() {
        wup wupVarZ = xup.z();
        wupVarZ.k();
        ((xup) wupVarZ.c).A(this.b);
        if (this.d) {
            htv htvVar = htv.GAUGES_AND_SYSTEM_EVENTS;
            wupVarZ.k();
            ((xup) wupVarZ.c).w(htvVar);
        }
        return (xup) wupVarZ.i();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean e() {
        zt5 zt5Var;
        long jLongValue;
        long jA = this.c.a() / 60000000;
        ws5 ws5VarE = ws5.e();
        ws5VarE.getClass();
        synchronized (zt5.class) {
            zt5Var = zt5.g;
            if (zt5Var == null) {
                zt5Var = new zt5();
                zt5.g = zt5Var;
            }
        }
        yao yaoVarJ = ws5VarE.j(zt5Var);
        if (!yaoVarJ.b() || ((Long) yaoVarJ.a()).longValue() <= 0) {
            yao yaoVar = ws5VarE.a.getLong("fpr_session_max_duration_min");
            if (!yaoVar.b() || ((Long) yaoVar.a()).longValue() <= 0) {
                yao yaoVarC = ws5VarE.c(zt5Var);
                jLongValue = (!yaoVarC.b() || ((Long) yaoVarC.a()).longValue() <= 0) ? 240L : ((Long) yaoVarC.a()).longValue();
            } else {
                ws5VarE.c.e(((Long) yaoVar.a()).longValue(), "com.google.firebase.perf.SessionsMaxDurationMinutes");
                jLongValue = ((Long) yaoVar.a()).longValue();
            }
        } else {
            jLongValue = ((Long) yaoVarJ.a()).longValue();
        }
        return jA > jLongValue;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.b);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.c, 0);
    }

    public PerfSession(String str, jy9 jy9Var) {
        this.d = false;
        this.b = str;
        this.c = new Timer();
    }
}
