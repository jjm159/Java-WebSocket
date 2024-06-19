/*
 * Copyright (c) 2010-2020 Nathan Rajlich
 *
 *  Permission is hereby granted, free of charge, to any person
 *  obtaining a copy of this software and associated documentation
 *  files (the "Software"), to deal in the Software without
 *  restriction, including without limitation the rights to use,
 *  copy, modify, merge, publish, distribute, sublicense, and/or sell
 *  copies of the Software, and to permit persons to whom the
 *  Software is furnished to do so, subject to the following
 *  conditions:
 *
 *  The above copyright notice and this permission notice shall be
 *  included in all copies or substantial portions of the Software.
 *
 *  THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 *  EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES
 *  OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 *  NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT
 *  HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY,
 *  WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
 *  FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR
 *  OTHER DEALINGS IN THE SOFTWARE.
 */

package org.java_websocket.exceptions;

/**
 * exception which indicates that a invalid data was received
 */
public class InvalidDataException extends Exception {

  /**
   * Serializable
   */
  private static final long serialVersionUID = 3731842424390998726L;

  /**
   * attribute which closecode will be returned
   */
  private final int closecode;

  /**
   * attribute which HTTP error status code will be returned on handshake rejection, or null to use
   * the default (404)
   *
   * @since 1.6.1
   */
  private final Integer httpErrorCode;

  /**
   * constructor for a InvalidDataException
   *
   * @param closecode the closecode which will be returned
   */
  public InvalidDataException(int closecode) {
    this.closecode = closecode;
    this.httpErrorCode = null;
  }

  /**
   * constructor for a InvalidDataException
   *
   * @param closecode     the closecode which will be returned
   * @param httpErrorCode the HTTP error status code which will be returned
   * @since 1.6.1
   */
  public InvalidDataException(int closecode, int httpErrorCode) {
    this.closecode = closecode;
    this.httpErrorCode = httpErrorCode;
  }

  /**
   * constructor for a InvalidDataException.
   *
   * @param closecode the closecode which will be returned.
   * @param s         the detail message.
   */
  public InvalidDataException(int closecode, String s) {
    super(s);
    this.closecode = closecode;
    this.httpErrorCode = null;
  }

  /**
   * constructor for a InvalidDataException.
   *
   * @param closecode     the closecode which will be returned.
   * @param s             the detail message.
   * @param httpErrorCode the HTTP error status code which will be returned.
   * @since 1.6.1
   */
  public InvalidDataException(int closecode, String s, int httpErrorCode) {
    super(s);
    this.closecode = closecode;
    this.httpErrorCode = httpErrorCode;
  }

  /**
   * constructor for a InvalidDataException.
   *
   * @param closecode the closecode which will be returned.
   * @param t         the throwable causing this exception.
   */
  public InvalidDataException(int closecode, Throwable t) {
    super(t);
    this.closecode = closecode;
    this.httpErrorCode = null;
  }

  /**
   * constructor for a InvalidDataException.
   *
   * @param closecode     the closecode which will be returned.
   * @param t             the throwable causing this exception.
   * @param httpErrorCode the HTTP error status code which will be returned.
   * @since 1.6.1
   */
  public InvalidDataException(int closecode, Throwable t, int httpErrorCode) {
    super(t);
    this.closecode = closecode;
    this.httpErrorCode = httpErrorCode;
  }

  /**
   * constructor for a InvalidDataException.
   *
   * @param closecode the closecode which will be returned.
   * @param s         the detail message.
   * @param t         the throwable causing this exception.
   */
  public InvalidDataException(int closecode, String s, Throwable t) {
    super(s, t);
    this.closecode = closecode;
    this.httpErrorCode = null;
  }

  /**
   * constructor for a InvalidDataException.
   *
   * @param closecode     the closecode which will be returned.
   * @param s             the detail message.
   * @param t             the throwable causing this exception.
   * @param httpErrorCode the HTTP error status code which will be returned.
   * @since 1.6.1
   */
  public InvalidDataException(int closecode, String s, Throwable t, int httpErrorCode) {
    super(s, t);
    this.closecode = closecode;
    this.httpErrorCode = httpErrorCode;
  }

  /**
   * Getter closecode
   *
   * @return the closecode
   */
  public int getCloseCode() {
    return closecode;
  }

  /**
   * Getter httpErrorCode
   *
   * @return the HTTP error status code, or null if not explicitly set
   * @since 1.6.1
   */
  public Integer getHttpErrorCode() {
    return httpErrorCode;
  }

}
