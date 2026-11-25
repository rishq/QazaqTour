package com.qazaqtour.qazaqtour.track.util;

import android.location.Location;
import defpackage.lbz;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class TrackPointLocationUtil {
    private TrackPointLocationUtil() {
    }

    public static void populateFromLocation(lbz lbzVar, Location location) {
        lbzVar.setAccuracy(location.getAccuracy());
        lbzVar.setAltitude(location.getAltitude());
        lbzVar.setBearing(location.getBearing());
        lbzVar.setLatitude(location.getLatitude());
        lbzVar.setLongitude(location.getLongitude());
        lbzVar.setSpeed(location.getSpeed());
        lbzVar.setTime(location.getTime());
    }
}
