package in.co.rays.proj04.model;

import in.co.rays.proj04.bean.MarksheetBean;
import in.co.rays.proj04.exception.ApplicationException;
import in.co.rays.proj04.exception.DuplicateRecordException;

public class MarsheetModel extends BaseModel<MarksheetBean> {

	@Override
	public long add(MarksheetBean bean) throws ApplicationException, DuplicateRecordException {
		
		return 0;
	}

	@Override
	public void update(MarksheetBean bean) throws ApplicationException, DuplicateRecordException {
		
		
	}

	@Override
	public String getTable() {
		
		return null;
	}

	@Override
	public MarksheetBean getBean() {
		
		return null;
	}

	@Override
	public String getWhereClause(MarksheetBean bean) {
		
		return null;
	}

}
