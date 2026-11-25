package com.qazaqtour.shared.custom.route.gallery.ui;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.ui.platform.ComposeView;
import defpackage.aqu;
import defpackage.as7;
import defpackage.cs7;
import defpackage.d6e;
import defpackage.dy9;
import defpackage.el20;
import defpackage.fbu;
import defpackage.g7;
import defpackage.gh5;
import defpackage.hza;
import defpackage.jg3;
import defpackage.mk1;
import defpackage.myh;
import defpackage.tos;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vlf;
import defpackage.x5;
import defpackage.yr7;
import defpackage.zr7;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class CustomRoutePhotoTourActivity extends mk1 {
    public static final /* synthetic */ int g = 0;
    public el20 c;
    public aqu d;
    public final v2y e = myh.b(new x5(this, this, 16));
    public final g7 f = new g7(tos.a.b(cs7.class), new as7(this, 0), new zr7(this, (byte) 0), new as7(this, 1));

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/qazaqtour/shared/custom/route/gallery/ui/CustomRoutePhotoTourActivity$CustomRoutePhotoTourArgs;", "Landroid/os/Parcelable;", "com/qazaqtour/shared/custom/route/gallery/ui/a", "shared-custom-route-gallery-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class CustomRoutePhotoTourArgs implements Parcelable {
        public static final Parcelable.Creator<CustomRoutePhotoTourArgs> CREATOR = new a();
        public final Long b;
        public final String c;
        public final double d;
        public final List e;
        public final int f;
        public final com.qazaqtour.shared.custom.route.gallery.ui.a g;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<CustomRoutePhotoTourArgs> {
            @Override // android.os.Parcelable.Creator
            public final CustomRoutePhotoTourArgs createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new CustomRoutePhotoTourArgs(parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), parcel.readDouble(), parcel.createStringArrayList(), parcel.readInt(), com.qazaqtour.shared.custom.route.gallery.ui.a.valueOf(parcel.readString()));
            }

            @Override // android.os.Parcelable.Creator
            public final CustomRoutePhotoTourArgs[] newArray(int i) {
                return new CustomRoutePhotoTourArgs[i];
            }
        }

        public CustomRoutePhotoTourArgs(Long l, String str, double d, ArrayList arrayList, int i, com.qazaqtour.shared.custom.route.gallery.ui.a aVar) {
            str.getClass();
            arrayList.getClass();
            aVar.getClass();
            this.b = l;
            this.c = str;
            this.d = d;
            this.e = arrayList;
            this.f = i;
            this.g = aVar;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CustomRoutePhotoTourArgs)) {
                return false;
            }
            CustomRoutePhotoTourArgs customRoutePhotoTourArgs = (CustomRoutePhotoTourArgs) obj;
            return Intrinsics.f(this.b, customRoutePhotoTourArgs.b) && Intrinsics.f(this.c, customRoutePhotoTourArgs.c) && Double.compare(this.d, customRoutePhotoTourArgs.d) == 0 && Intrinsics.f(this.e, customRoutePhotoTourArgs.e) && this.f == customRoutePhotoTourArgs.f && this.g == customRoutePhotoTourArgs.g;
        }

        public final int hashCode() {
            Long l = this.b;
            return this.g.hashCode() + d6e.a(this.f, fbu.b(jg3.a(this.d, fbu.a((l == null ? 0 : l.hashCode()) * 31, 31, this.c), 31), 31, this.e), 31);
        }

        public final String toString() {
            StringBuilder sbG = hza.g("CustomRoutePhotoTourArgs(customRouteRemoteId=", this.b, ", routeName=", this.c, ", length=");
            sbG.append(this.d);
            sbG.append(", routePolylines=");
            sbG.append(this.e);
            sbG.append(", photoCount=");
            sbG.append(this.f);
            sbG.append(", layoutMode=");
            sbG.append(this.g);
            sbG.append(")");
            return sbG.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            Long l = this.b;
            if (l == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeLong(l.longValue());
            }
            parcel.writeString(this.c);
            parcel.writeDouble(this.d);
            parcel.writeStringList(this.e);
            parcel.writeInt(this.f);
            parcel.writeString(this.g.name());
        }
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        dy9.b(this, null, 3);
        ut3.w0(this);
        super.onCreate(bundle);
        ComposeView composeView = new ComposeView(this, null, 6);
        composeView.setViewCompositionStrategy(vlf.w);
        composeView.setContent(new gh5(true, 1195507299, new yr7(this, (byte) 0)));
        setContentView(composeView);
    }
}
