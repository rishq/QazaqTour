package com.alltrails.alltrails.ui.ads;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.pyg;
import defpackage.qyg;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/alltrails/ui/ads/InterstitialAdConfig;", "Landroid/os/Parcelable;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class InterstitialAdConfig implements Parcelable {
    public static final Parcelable.Creator<InterstitialAdConfig> CREATOR = new a();
    public final qyg b;
    public final pyg c;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<InterstitialAdConfig> {
        @Override // android.os.Parcelable.Creator
        public final InterstitialAdConfig createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new InterstitialAdConfig(qyg.valueOf(parcel.readString()), pyg.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final InterstitialAdConfig[] newArray(int i) {
            return new InterstitialAdConfig[i];
        }
    }

    public InterstitialAdConfig(qyg qygVar, pyg pygVar) {
        qygVar.getClass();
        pygVar.getClass();
        this.b = qygVar;
        this.c = pygVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterstitialAdConfig)) {
            return false;
        }
        InterstitialAdConfig interstitialAdConfig = (InterstitialAdConfig) obj;
        return this.b == interstitialAdConfig.b && this.c == interstitialAdConfig.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "InterstitialAdConfig(trigger=" + this.b + ", adSize=" + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.b.name());
        parcel.writeString(this.c.name());
    }
}
