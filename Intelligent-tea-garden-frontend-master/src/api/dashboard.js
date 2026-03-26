import request from './request'

export const getDashboardOverview = (teagardenNo, areaNo) => {
  return request.get({
    url: '/api/dashboard/overview',
    params: {
      teagardenNo,
      areaNo,
    }
  })
}
