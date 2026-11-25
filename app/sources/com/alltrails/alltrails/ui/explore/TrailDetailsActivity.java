package com.alltrails.alltrails.ui.explore;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.explore.TrailDetailsActivity;
import com.alltrails.alltrails.ui.explore.b;
import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import defpackage.akz;
import defpackage.baj;
import defpackage.baw;
import defpackage.d810;
import defpackage.djq;
import defpackage.dms;
import defpackage.dy9;
import defpackage.ehb;
import defpackage.el20;
import defpackage.fmy;
import defpackage.g7;
import defpackage.hi8;
import defpackage.io6;
import defpackage.jht;
import defpackage.k7i;
import defpackage.lce;
import defpackage.ln1;
import defpackage.lqw;
import defpackage.lu6;
import defpackage.m7i;
import defpackage.myh;
import defpackage.nuf;
import defpackage.nz9;
import defpackage.oit;
import defpackage.osy;
import defpackage.plz;
import defpackage.psy;
import defpackage.q2j;
import defpackage.s9;
import defpackage.tfj;
import defpackage.ti00;
import defpackage.tlz;
import defpackage.tos;
import defpackage.u;
import defpackage.un8;
import defpackage.v2y;
import defpackage.v39;
import defpackage.vbh;
import defpackage.vlz;
import defpackage.w7i;
import defpackage.wtz;
import defpackage.x710;
import defpackage.xlz;
import defpackage.xyb;
import defpackage.ycd;
import defpackage.yj;
import defpackage.ylz;
import defpackage.yqt;
import defpackage.zlz;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class TrailDetailsActivity extends nuf implements psy, nz9, yqt {
    public static final /* synthetic */ int I = 0;
    public s9 A;
    public jht B;
    public tlz C;
    public d810 D;
    public io6 E;
    public io6 F;
    public final g7 G;
    public final yj H = q2j.T(this, new lqw((Object) this, (byte) 21));
    public final v2y r;
    public ti00 s;
    public x710 t;
    public xyb u;
    public el20 v;
    public hi8 w;
    public lce x;
    public akz y;
    public baw z;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/ui/explore/TrailDetailsActivity$Action;", "Landroid/os/Parcelable;", "FromEntity", "StartDownload", "Lcom/alltrails/alltrails/ui/explore/TrailDetailsActivity$Action$FromEntity;", "Lcom/alltrails/alltrails/ui/explore/TrailDetailsActivity$Action$StartDownload;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @v39
    public interface Action extends Parcelable {

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/alltrails/ui/explore/TrailDetailsActivity$Action$FromEntity;", "Lcom/alltrails/alltrails/ui/explore/TrailDetailsActivity$Action;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class FromEntity implements Action {
            public static final Parcelable.Creator<FromEntity> CREATOR = new a();
            public final String b;
            public final long c;

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
            public static final class a implements Parcelable.Creator<FromEntity> {
                @Override // android.os.Parcelable.Creator
                public final FromEntity createFromParcel(Parcel parcel) {
                    parcel.getClass();
                    return new FromEntity(parcel.readString(), parcel.readLong());
                }

                @Override // android.os.Parcelable.Creator
                public final FromEntity[] newArray(int i) {
                    return new FromEntity[i];
                }
            }

            public FromEntity(String str, long j) {
                str.getClass();
                this.b = str;
                this.c = j;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof FromEntity)) {
                    return false;
                }
                FromEntity fromEntity = (FromEntity) obj;
                return Intrinsics.f(this.b, fromEntity.b) && this.c == fromEntity.c;
            }

            public final int hashCode() {
                return Long.hashCode(this.c) + (this.b.hashCode() * 31);
            }

            public final String toString() {
                StringBuilder sbT = u.t(this.c, "FromEntity(entityType=", this.b, ", entityId=");
                sbT.append(")");
                return sbT.toString();
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeString(this.b);
                parcel.writeLong(this.c);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/alltrails/ui/explore/TrailDetailsActivity$Action$StartDownload;", "Lcom/alltrails/alltrails/ui/explore/TrailDetailsActivity$Action;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class StartDownload implements Action {
            public static final StartDownload b = new StartDownload();
            public static final Parcelable.Creator<StartDownload> CREATOR = new a();

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
            public static final class a implements Parcelable.Creator<StartDownload> {
                @Override // android.os.Parcelable.Creator
                public final StartDownload createFromParcel(Parcel parcel) {
                    parcel.getClass();
                    parcel.readInt();
                    return StartDownload.b;
                }

                @Override // android.os.Parcelable.Creator
                public final StartDownload[] newArray(int i) {
                    return new StartDownload[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof StartDownload);
            }

            public final int hashCode() {
                return -573571635;
            }

            public final String toString() {
                return "StartDownload";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeInt(1);
            }
        }
    }

    public TrailDetailsActivity() {
        final byte b = 0;
        this.r = myh.b(new Function0(this) { // from class: slz
            public final /* synthetic */ TrailDetailsActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                TrailDetailsActivity trailDetailsActivity = this.c;
                switch (b2) {
                    case 0:
                        int i = TrailDetailsActivity.I;
                        Intent intent = trailDetailsActivity.getIntent();
                        intent.getClass();
                        long longExtra = intent.getLongExtra("TRAIL_REMOTE_ID", 0L);
                        String stringExtra = intent.getStringExtra("TRAIL_SLUG");
                        TrailDetailsActivity.Action action = (TrailDetailsActivity.Action) w7.n(intent, "TRAIL_ACTION", TrailDetailsActivity.Action.class);
                        return new vlz(longExtra, stringExtra, action != null ? b.a(action) : null, intent.getBooleanExtra("SHOW_CLOSE_NAV_ID", false), (Uri) w7.n(intent, "ORIGINAL_URI", Uri.class), intent.getStringExtra("TOOLTIP_ID"));
                    default:
                        el20 el20Var = trailDetailsActivity.v;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        });
        final byte b2 = 1;
        this.G = new g7(tos.a.b(dms.class), new zlz(this, b), new Function0(this) { // from class: slz
            public final /* synthetic */ TrailDetailsActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                TrailDetailsActivity trailDetailsActivity = this.c;
                switch (b3) {
                    case 0:
                        int i = TrailDetailsActivity.I;
                        Intent intent = trailDetailsActivity.getIntent();
                        intent.getClass();
                        long longExtra = intent.getLongExtra("TRAIL_REMOTE_ID", 0L);
                        String stringExtra = intent.getStringExtra("TRAIL_SLUG");
                        TrailDetailsActivity.Action action = (TrailDetailsActivity.Action) w7.n(intent, "TRAIL_ACTION", TrailDetailsActivity.Action.class);
                        return new vlz(longExtra, stringExtra, action != null ? b.a(action) : null, intent.getBooleanExtra("SHOW_CLOSE_NAV_ID", false), (Uri) w7.n(intent, "ORIGINAL_URI", Uri.class), intent.getStringExtra("TOOLTIP_ID"));
                    default:
                        el20 el20Var = trailDetailsActivity.v;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        }, new zlz(this, b2));
    }

    @Override // defpackage.psy
    public final ehb a() {
        xyb xybVar = this.u;
        if (xybVar != null) {
            return xybVar.a();
        }
        Intrinsics.l("tileResourceProvider");
        throw null;
    }

    @Override // defpackage.yqt
    public final void d(oit oitVar, boolean z) {
        tfj.i(this.k.a(), "TrailDetailsActivity", "trail review onReviewDataSubmit: update " + oitVar, null, 12);
        ln1.f0(vbh.B(getLifecycle()), null, null, new ylz(oitVar, this, null), 3);
    }

    @Override // defpackage.psy
    public final osy e() {
        xyb xybVar = this.u;
        if (xybVar != null) {
            return xybVar.e();
        }
        Intrinsics.l("tileResourceProvider");
        throw null;
    }

    @Override // defpackage.yqt
    public final void f(oit oitVar) {
        tfj.i(this.k.a(), "TrailDetailsActivity", "trail review onReviewDataUpdate: update " + oitVar, null, 12);
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Continuation continuation = null;
        byte b = 3;
        dy9.b(this, null, 3);
        setContentView(R.layout.activity_trail_details);
        x710 x710Var = this.t;
        if (x710Var == null) {
            Intrinsics.l("ugcStickySortTypeManager");
            throw null;
        }
        x710Var.a();
        m7i lifecycle = getLifecycle();
        xyb xybVar = this.u;
        if (xybVar == null) {
            Intrinsics.l("tileResourceProvider");
            throw null;
        }
        lifecycle.a(xybVar);
        un8 un8Var = new un8(this);
        ycd ycdVarC6 = ((dms) this.G.getValue()).C6();
        ln1.f0(vbh.B(getLifecycle()), null, null, new djq(un8Var, k7i.STARTED, ycdVarC6, (Continuation) null, (Object) this, (byte) 27), 3);
        byte b2 = 1;
        if (getSupportFragmentManager().F("TrailDetailsFragment") == null) {
            vlz vlzVar = (vlz) this.r.getValue();
            if (vlzVar.d() != 0) {
                wtz wtzVar = TrailDetailsFragment.A2;
                long jD = vlzVar.d();
                plz plzVarA = vlzVar.a();
                boolean zB = vlzVar.b();
                String strC = vlzVar.c();
                wtzVar.getClass();
                TrailDetailsFragment trailDetailsFragmentB = wtz.b(jD, plzVarA, zB, strC);
                y supportFragmentManager = getSupportFragmentManager();
                supportFragmentManager.getClass();
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
                aVar.n(R.id.full_screen_layout, trailDetailsFragmentB, "TrailDetailsFragment");
                aVar.h(false, true);
            } else {
                String strE = vlzVar.e();
                if (strE == null || strE.length() <= 0) {
                    tfj.i(this.k.a(), "TrailDetailsFragment", "insufficient information to launch trail details fragment, empty slug and trail id", null, 12);
                } else {
                    w7i w7iVarB = vbh.B(getLifecycle());
                    io6 io6Var = this.E;
                    if (io6Var == null) {
                        Intrinsics.l("dispatcherIO");
                        throw null;
                    }
                    ln1.f0(w7iVarB, io6Var, null, new lu6(this, strE, vlzVar, null), 2);
                }
            }
        }
        ln1.f0(vbh.B(getLifecycle()), null, null, new xlz(this, continuation, b2), 3);
        ln1.f0(vbh.B(getLifecycle()), null, null, new xlz(this, continuation, b), 3);
        d810 d810Var = this.D;
        if (d810Var != null) {
            baj.b0(this, d810Var, new fmy((byte) 27), "TrailDetailsActivity-ui-alerts");
        } else {
            Intrinsics.l("uiAlertConnection");
            throw null;
        }
    }

    @Override // defpackage.z13, defpackage.mk1, androidx.fragment.app.q, android.app.Activity
    public final void onDestroy() {
        this.j.d();
        super.onDestroy();
    }

    @Override // defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        ((dms) this.G.getValue()).B6();
    }

    @Override // defpackage.z13
    public final boolean u() {
        return true;
    }

    @Override // defpackage.yqt
    public final void b() {
    }
}
