package com.zobayer.stock.util.datatables;

import org.springframework.util.StringUtils;

import javax.servlet.http.HttpServletRequest;

/**
 * Author: Zobayer
 * Date: 1/9/2016
 * Time: 7:29 PM
 */
public class DataTablesParamUtility {

    public static DataTableParamModel getParameters(HttpServletRequest request) {

        DataTableParamModel parameters = null;

        if (!StringUtils.isEmpty(request.getParameter("sEcho"))) {
            parameters = new DataTableParamModel();

            parameters.setsEcho(request.getParameter("sEcho"));
            parameters.setsSearch(request.getParameter("sSearch"));
            parameters.setsColumns(request.getParameter("sColumns"));
            parameters.setiDisplayStart(Integer.parseInt(request.getParameter("iDisplayStart")));
            parameters.setiDisplayLength(Integer.parseInt(request.getParameter("iDisplayLength")));
            parameters.setiColumns(Integer.parseInt(request.getParameter("iColumns")));
            parameters.setiSortingCols(Integer.parseInt(request.getParameter("iSortingCols")));
            parameters.setiSortColumnIndex(Integer.parseInt(request.getParameter("iSortCol_0")));
            parameters.setsSortDirection(request.getParameter("sSortDir_0"));
        }

        return parameters;
    }

}
