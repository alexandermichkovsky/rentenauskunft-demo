package de.beispiel.rentenauskunft.vergleich.playwright.pages;

import com.microsoft.playwright.Page;

/** Gemeinsame Basis aller Playwright-Page-Objects. */
public abstract class BasisSeite {

    protected final Page page;
    protected final String url;

    protected BasisSeite(Page page, String url) {
        this.page = page;
        this.url = url;
    }

    public void oeffnen() {
        page.navigate(url);
    }
}
