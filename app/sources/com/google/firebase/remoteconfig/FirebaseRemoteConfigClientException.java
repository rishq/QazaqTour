package com.google.firebase.remoteconfig;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class FirebaseRemoteConfigClientException extends FirebaseRemoteConfigException {
    public FirebaseRemoteConfigClientException() {
        super("Unable to connect to the server. Check your connection and try again.");
    }

    public FirebaseRemoteConfigClientException(String str, Exception exc) {
        super(str, exc);
    }

    public FirebaseRemoteConfigClientException(String str) {
        super(str);
    }
}
