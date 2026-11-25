package com.alltrails.landmarklens.pngtoglb;

import defpackage.d6e;
import defpackage.rr4;
import defpackage.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/alltrails/landmarklens/pngtoglb/NativeTile;", "", "inFile", "", "zoom", "", "x", "y", "<init>", "(Ljava/lang/String;III)V", "getInFile", "()Ljava/lang/String;", "getZoom", "()I", "getX", "getY", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "png_to_glb_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NativeTile {
    private final String inFile;
    private final int x;
    private final int y;
    private final int zoom;

    public NativeTile(String str, int i, int i2, int i3) {
        str.getClass();
        this.inFile = str;
        this.zoom = i;
        this.x = i2;
        this.y = i3;
    }

    public static /* synthetic */ NativeTile copy$default(NativeTile nativeTile, String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = nativeTile.inFile;
        }
        if ((i4 & 2) != 0) {
            i = nativeTile.zoom;
        }
        if ((i4 & 4) != 0) {
            i2 = nativeTile.x;
        }
        if ((i4 & 8) != 0) {
            i3 = nativeTile.y;
        }
        return nativeTile.copy(str, i, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInFile() {
        return this.inFile;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getZoom() {
        return this.zoom;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getY() {
        return this.y;
    }

    public final NativeTile copy(String inFile, int zoom, int x, int y) {
        inFile.getClass();
        return new NativeTile(inFile, zoom, x, y);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeTile)) {
            return false;
        }
        NativeTile nativeTile = (NativeTile) other;
        return Intrinsics.f(this.inFile, nativeTile.inFile) && this.zoom == nativeTile.zoom && this.x == nativeTile.x && this.y == nativeTile.y;
    }

    public final String getInFile() {
        return this.inFile;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public final int getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        return Integer.hashCode(this.y) + d6e.a(this.x, d6e.a(this.zoom, this.inFile.hashCode() * 31, 31), 31);
    }

    public String toString() {
        String str = this.inFile;
        return rr4.g(this.x, this.y, ", y=", ")", u.s(this.zoom, "NativeTile(inFile=", str, ", zoom=", ", x="));
    }
}
