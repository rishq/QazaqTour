package com.github.scribejava.core.exceptions;

import defpackage.sb60;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class OAuthParametersMissingException extends OAuthException {
    public OAuthParametersMissingException(sb60 sb60Var) {
        super("Could not find oauth parameters in request: " + sb60Var + ". OAuth parameters must be specified with the addOAuthParameter() method", null);
    }
}
