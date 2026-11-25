package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.j52;
import defpackage.yqk;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;
    public final Bundle b;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class a implements Parcelable.Creator<MediaMetadataCompat> {
        @Override // android.os.Parcelable.Creator
        public final MediaMetadataCompat createFromParcel(Parcel parcel) {
            return new MediaMetadataCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final MediaMetadataCompat[] newArray(int i) {
            return new MediaMetadataCompat[i];
        }
    }

    static {
        j52 j52Var = new j52(0);
        j52Var.put("android.media.metadata.TITLE", 1);
        j52Var.put("android.media.metadata.ARTIST", 1);
        j52Var.put("android.media.metadata.DURATION", 0);
        j52Var.put("android.media.metadata.ALBUM", 1);
        j52Var.put("android.media.metadata.AUTHOR", 1);
        j52Var.put("android.media.metadata.WRITER", 1);
        j52Var.put("android.media.metadata.COMPOSER", 1);
        j52Var.put("android.media.metadata.COMPILATION", 1);
        j52Var.put("android.media.metadata.DATE", 1);
        j52Var.put("android.media.metadata.YEAR", 0);
        j52Var.put("android.media.metadata.GENRE", 1);
        j52Var.put("android.media.metadata.TRACK_NUMBER", 0);
        j52Var.put("android.media.metadata.NUM_TRACKS", 0);
        j52Var.put("android.media.metadata.DISC_NUMBER", 0);
        j52Var.put("android.media.metadata.ALBUM_ARTIST", 1);
        j52Var.put("android.media.metadata.ART", 2);
        j52Var.put("android.media.metadata.ART_URI", 1);
        j52Var.put("android.media.metadata.ALBUM_ART", 2);
        j52Var.put("android.media.metadata.ALBUM_ART_URI", 1);
        j52Var.put("android.media.metadata.USER_RATING", 3);
        j52Var.put("android.media.metadata.RATING", 3);
        j52Var.put("android.media.metadata.DISPLAY_TITLE", 1);
        j52Var.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        j52Var.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        j52Var.put("android.media.metadata.DISPLAY_ICON", 2);
        j52Var.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        j52Var.put("android.media.metadata.MEDIA_ID", 1);
        j52Var.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        j52Var.put("android.media.metadata.MEDIA_URI", 1);
        j52Var.put("android.media.metadata.ADVERTISEMENT", 0);
        j52Var.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        CREATOR = new a();
    }

    public MediaMetadataCompat(Parcel parcel) {
        this.b = parcel.readBundle(yqk.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.b);
    }
}
