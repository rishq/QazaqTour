package com.qazaqtour.parks.download.ui.education.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.qazaqtour.infra.ui.compose.fragment.ComposeFragment;
import defpackage.aqu;
import defpackage.d8j;
import defpackage.f6s;
import defpackage.fbu;
import defpackage.g7;
import defpackage.p45;
import defpackage.pap;
import defpackage.qk5;
import defpackage.qyn;
import defpackage.rk5;
import defpackage.rr4;
import defpackage.tos;
import defpackage.vap;
import defpackage.w5l;
import defpackage.wce;
import defpackage.yo0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/parks/download/ui/education/navigation/ParkDownloadEducationFragment;", "Lcom/qazaqtour/infra/ui/compose/fragment/ComposeFragment;", "<init>", "()V", "ParkDownloadEducationInfo", "parks-download-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ParkDownloadEducationFragment extends ComposeFragment {
    public aqu b;
    public final g7 c = p45.z(this, tos.a.b(vap.class), new pap(this, (byte) 0), new pap(this, (byte) 1));

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/parks/download/ui/education/navigation/ParkDownloadEducationFragment$ParkDownloadEducationInfo;", "Landroid/os/Parcelable;", "parks-download-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class ParkDownloadEducationInfo implements Parcelable {
        public static final Parcelable.Creator<ParkDownloadEducationInfo> CREATOR = new a();
        public final long b;
        public final String c;
        public final Integer d;
        public final Long e;
        public final yo0 f;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<ParkDownloadEducationInfo> {
            @Override // android.os.Parcelable.Creator
            public final ParkDownloadEducationInfo createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new ParkDownloadEducationInfo(parcel.readLong(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null, yo0.valueOf(parcel.readString()));
            }

            @Override // android.os.Parcelable.Creator
            public final ParkDownloadEducationInfo[] newArray(int i) {
                return new ParkDownloadEducationInfo[i];
            }
        }

        public ParkDownloadEducationInfo(long j, String str, Integer num, Long l, yo0 yo0Var) {
            str.getClass();
            yo0Var.getClass();
            this.b = j;
            this.c = str;
            this.d = num;
            this.e = l;
            this.f = yo0Var;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParkDownloadEducationInfo)) {
                return false;
            }
            ParkDownloadEducationInfo parkDownloadEducationInfo = (ParkDownloadEducationInfo) obj;
            return this.b == parkDownloadEducationInfo.b && Intrinsics.f(this.c, parkDownloadEducationInfo.c) && Intrinsics.f(this.d, parkDownloadEducationInfo.d) && Intrinsics.f(this.e, parkDownloadEducationInfo.e) && this.f == parkDownloadEducationInfo.f;
        }

        public final int hashCode() {
            int iA = fbu.a(Long.hashCode(this.b) * 31, 31, this.c);
            Integer num = this.d;
            int iHashCode = (iA + (num == null ? 0 : num.hashCode())) * 31;
            Long l = this.e;
            return this.f.hashCode() + ((iHashCode + (l != null ? l.hashCode() : 0)) * 31);
        }

        public final String toString() {
            StringBuilder sbS = rr4.s(this.b, "ParkDownloadEducationInfo(parkId=", ", parkName=", this.c);
            sbS.append(", parkTrailCount=");
            sbS.append(this.d);
            sbS.append(", parkDownloadSizeMb=");
            sbS.append(this.e);
            sbS.append(", parkDownloadLocation=");
            sbS.append(this.f);
            sbS.append(")");
            return sbS.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeLong(this.b);
            parcel.writeString(this.c);
            Integer num = this.d;
            if (num == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num.intValue());
            }
            Long l = this.e;
            if (l == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeLong(l.longValue());
            }
            parcel.writeString(this.f.name());
        }
    }

    @Override // com.qazaqtour.infra.ui.compose.fragment.ComposeFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-6154959);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vap vapVar = (vap) this.c.getValue();
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new qyn(this, (byte) 9);
                wceVar.R0(objO0);
            }
            d8j.i(vapVar, (Function0) objO0, wceVar, 8);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w5l(this, i, (byte) 23);
        }
    }
}
