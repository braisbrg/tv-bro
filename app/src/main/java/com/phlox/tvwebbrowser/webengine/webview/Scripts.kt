package com.phlox.tvwebbrowser.webengine.webview

object Scripts {
    /**
     * The address of the link, or of the image or media, at a point of the view given as fractions of its size;
     * null when there is none. The page is asked what is there now: after a window was over the page (a menu, a
     * question) WebView may tell it no more moves of the cursor, and the last element it saw is another one.
     */
    fun linkAt(x: Float, y: Float) = """
(function() {
  var view = window.visualViewport || {offsetLeft: 0, offsetTop: 0, width: innerWidth, height: innerHeight};
  var element = document.elementFromPoint(view.offsetLeft + $x * view.width, view.offsetTop + $y * view.height);
  if (!element) return null;
  if (typeof element.src == 'string' && element.src) return element.src;
  var link = element.closest('a[href]');
  return link && typeof link.href == 'string' ? link.href : null;
})()"""
}
