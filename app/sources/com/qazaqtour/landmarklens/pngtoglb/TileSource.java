package com.qazaqtour.landmarklens.pngtoglb;

import defpackage.d6e;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\b\tR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/qazaqtour/landmarklens/pngtoglb/TileSource;", "", "ordinal", "", "getOrdinal", "()I", "tileSizePx", "getTileSizePx", "Mapbox", "Mapzen", "Lcom/qazaqtour/landmarklens/pngtoglb/TileSource$Mapbox;", "Lcom/qazaqtour/landmarklens/pngtoglb/TileSource$Mapzen;", "png_to_glb_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TileSource {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/qazaqtour/landmarklens/pngtoglb/TileSource$Mapbox;", "Lcom/qazaqtour/landmarklens/pngtoglb/TileSource;", "tileSizePx", "", "<init>", "(I)V", "getTileSizePx", "()I", "ordinal", "getOrdinal", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "png_to_glb_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Mapbox implements TileSource {
        private final int ordinal;
        private final int tileSizePx;

        public Mapbox(int i) {
            this.tileSizePx = i;
        }

        public static /* synthetic */ Mapbox copy$default(Mapbox mapbox, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = mapbox.tileSizePx;
            }
            return mapbox.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTileSizePx() {
            return this.tileSizePx;
        }

        public final Mapbox copy(int tileSizePx) {
            return new Mapbox(tileSizePx);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Mapbox) && this.tileSizePx == ((Mapbox) other).tileSizePx;
        }

        @Override // com.qazaqtour.landmarklens.pngtoglb.TileSource
        public int getOrdinal() {
            return this.ordinal;
        }

        @Override // com.qazaqtour.landmarklens.pngtoglb.TileSource
        public int getTileSizePx() {
            return this.tileSizePx;
        }

        public int hashCode() {
            return Integer.hashCode(this.tileSizePx);
        }

        public String toString() {
            return d6e.h(this.tileSizePx, "Mapbox(tileSizePx=", ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/qazaqtour/landmarklens/pngtoglb/TileSource$Mapzen;", "Lcom/qazaqtour/landmarklens/pngtoglb/TileSource;", "<init>", "()V", "ordinal", "", "getOrdinal", "()I", "tileSizePx", "getTileSizePx", "equals", "", "other", "", "hashCode", "toString", "", "png_to_glb_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Mapzen implements TileSource {
        public static final Mapzen INSTANCE = new Mapzen();
        private static final int ordinal = 1;
        private static final int tileSizePx = 256;

        private Mapzen() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Mapzen);
        }

        @Override // com.qazaqtour.landmarklens.pngtoglb.TileSource
        public int getOrdinal() {
            return ordinal;
        }

        @Override // com.qazaqtour.landmarklens.pngtoglb.TileSource
        public int getTileSizePx() {
            return tileSizePx;
        }

        public int hashCode() {
            return -1760794334;
        }

        public String toString() {
            return "Mapzen";
        }
    }

    int getOrdinal();

    int getTileSizePx();
}
