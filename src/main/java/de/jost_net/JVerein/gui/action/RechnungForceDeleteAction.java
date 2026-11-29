/**********************************************************************
 * This program is free software: you can redistribute it and/or modify it under the terms of the
 * GNU General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 *  This program is distributed in the hope that it will be useful,  but WITHOUT ANY WARRANTY; without
 *  even the implied warranty of  MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See
 *  the GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License along with this program.  If not,
 * see <http://www.gnu.org/licenses/>.
 *
 **********************************************************************/
package de.jost_net.JVerein.gui.action;

import java.rmi.RemoteException;

import de.jost_net.JVerein.rmi.JVereinDBObject;
import de.jost_net.JVerein.rmi.Rechnung;
import de.willuhn.util.ApplicationException;

/**
 * Löschen von Rechnungen auch wenn sie bereits versendet wurden.
 */
public class RechnungForceDeleteAction extends DeleteAction
{
  @Override
  protected String getText(JVereinDBObject[] object)
      throws RemoteException, ApplicationException
  {
    int versendet = 0;
    for (JVereinDBObject o : object)
    {
      if (o instanceof Rechnung && ((Rechnung) o).getVersanddatum() != null)
      {
        versendet++;
      }
    }
    String text = super.getText(object);
    if (versendet > 0)
    {
      text += "\n\nAchtung: "
          + (object.length == 1 ? "Die Rechnung wurde"
              : versendet + " der Rechnungen wurden")
          + " bereits versendet!";
    }
    return text;
  }

  @Override
  protected void doDelete(JVereinDBObject object, Integer selection)
      throws RemoteException, ApplicationException
  {
    if (!(object instanceof Rechnung))
    {
      return;
    }
    object.deleteForced();
  }
}
