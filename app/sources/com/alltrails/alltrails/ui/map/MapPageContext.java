package com.alltrails.alltrails.ui.map;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.wra;
import defpackage.yra;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002J\r\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/alltrails/alltrails/ui/map/MapPageContext;", "Landroid/os/Parcelable;", "", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Activity", "Explore", "Trail", "SavedMap", "Navigator", "CreateCustomMap", "EditCustomMap", "ListView", "Unknown", "ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MapPageContext implements Parcelable {
    public static final MapPageContext Activity;
    public static final Parcelable.Creator<MapPageContext> CREATOR;
    public static final MapPageContext CreateCustomMap;
    public static final MapPageContext EditCustomMap;
    public static final MapPageContext Explore;
    public static final MapPageContext ListView;
    public static final MapPageContext Navigator;
    public static final MapPageContext SavedMap;
    public static final MapPageContext Trail;
    public static final MapPageContext Unknown;
    public static final /* synthetic */ MapPageContext[] b;
    public static final /* synthetic */ yra c;

    static {
        MapPageContext mapPageContext = new MapPageContext("Activity", 0);
        Activity = mapPageContext;
        MapPageContext mapPageContext2 = new MapPageContext("Explore", 1);
        Explore = mapPageContext2;
        MapPageContext mapPageContext3 = new MapPageContext("Trail", 2);
        Trail = mapPageContext3;
        MapPageContext mapPageContext4 = new MapPageContext("SavedMap", 3);
        SavedMap = mapPageContext4;
        MapPageContext mapPageContext5 = new MapPageContext("Navigator", 4);
        Navigator = mapPageContext5;
        MapPageContext mapPageContext6 = new MapPageContext("CreateCustomMap", 5);
        CreateCustomMap = mapPageContext6;
        MapPageContext mapPageContext7 = new MapPageContext("EditCustomMap", 6);
        EditCustomMap = mapPageContext7;
        MapPageContext mapPageContext8 = new MapPageContext("ListView", 7);
        ListView = mapPageContext8;
        MapPageContext mapPageContext9 = new MapPageContext("Unknown", 8);
        Unknown = mapPageContext9;
        MapPageContext[] mapPageContextArr = {mapPageContext, mapPageContext2, mapPageContext3, mapPageContext4, mapPageContext5, mapPageContext6, mapPageContext7, mapPageContext8, mapPageContext9};
        b = mapPageContextArr;
        c = new yra(mapPageContextArr);
        CREATOR = new Parcelable.Creator<MapPageContext>() { // from class: com.alltrails.alltrails.ui.map.MapPageContext.a
            @Override // android.os.Parcelable.Creator
            public final MapPageContext createFromParcel(Parcel parcel) {
                parcel.getClass();
                return MapPageContext.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final MapPageContext[] newArray(int i) {
                return new MapPageContext[i];
            }
        };
    }

    public static wra getEntries() {
        return c;
    }

    public static MapPageContext valueOf(String str) {
        return (MapPageContext) Enum.valueOf(MapPageContext.class, str);
    }

    public static MapPageContext[] values() {
        return (MapPageContext[]) b.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(name());
    }
}
